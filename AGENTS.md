# Botanikos repository instructions

## Git and GitHub

The public source is [erydon-mod/botanikos](https://github.com/erydon-mod/botanikos).
The default branch is `main`. Use the authenticated `erydon-mod` account and a
GitHub noreply address for commits.

After review, an explicit request to **commit** includes a normal push of the
reviewed work unless the user specifies local only. Keep later unreviewed
work separate. Explain commits, pushes and their results briefly.

1. Confirm the checkout, branch, upstream and account. Fetch and check for
   divergence. Review the working tree and the entire outgoing change.
2. Check `gradle.properties`, `build.gradle`, the README and the current CI
   workflow. Follow the version rule below. Keep the README current and check
   both changelogs using the workflow below.
3. Run the relevant checks. For delivery, use Java 17 and
   `./gradlew check verifyTopiaryMigration` or the Windows wrapper. The server
   tests use a disposable world. Report visual checks separately from tests.
4. Stage explicit paths and review the staged diff. Keep commits focused.
   Preserve unrelated work. Exclude private paths, credentials, local settings,
   build output, logs, caches, IDE state and worlds. Keep intentional game
   resources, licences, artwork provenance and notices current.
5. Push normally to the intended branch. Compare the remote commit with the
   local commit, follow the Verify workflow and report the result. Diagnose a
   failed run and seek approval before pushing a correction.

Stop delivery if checks fail, the remote diverges, the identity is wrong or
the reviewed changes cannot be safely separated. Never force-push. Obtain
separate approval for rewriting history, deleting refs, merging pull requests,
publishing releases, changing repository settings or installing into any
profile outside the Botanikos workflow below.

## Botanikos changelog

For every player-visible change, update both the live changelog and
`CHANGELOG.md` in the same task, without waiting for a reminder or a push.
Include test builds and optional Axiom tools. Skip internal work with no
player impact. Reconcile the entries again when assigning a version or
confirming a public release.

1. Use the Google Sheets skill and the **Erydon** workbook linked under
   Changelogs in the local Collection guide. Confirm **CL Botanikos** in live
   metadata and check its headers, recent entries and dropdowns. Use
   **CL Erydon** only as a style reference. Keep the workbook link private.
2. Search by feature and version. Amend a matching draft, including when it
   moves to a numbered release. Preserve published history. For a new change,
   use the next unused table row after the last entry. Check A and C–H for
   existing content because B contains formulas even on empty rows.
3. Fill the columns as follows. Preserve the table, dropdowns, colours and
   wrapping. If the table is full, extend it with the same format and formula.
   - **A** — Use the actual three-part version from `gradle.properties` if
     it includes the change. Otherwise use `Unreleased` until a version is
     assigned. Keep separately distributed scripts distinct from JAR changes.
   - **B** — Leave the automatic entry number formula intact.
   - **C** — Enter the actual work date as a Sheets date displayed `d/m/yy`.
   - **D and H** — Leave the launch date blank and select `Draft`. Once a
     public release is verified, update the included rows to `Published` and
     enter the actual launch date. A build, push or submission alone is
     insufficient evidence.
   - **E** — Choose the matching change type from the live dropdown. Use
     `Added`, `Changed` or `Fixed` for routine entries.
   - **F and G** — Give the change a short title and two or three plain
     English sentences explaining what players can do, what changed and any
     installation or compatibility steps they need.
4. Read back the edited rows. Check the calculated entry numbers are unique,
   the dates and statuses agree, and the wording matches the local notes.
   Report the rows updated. If Sheets is unavailable, finish the local notes
   and report the exact pending edit so it can be retried without duplication.

## Mod versions and test JARs

Use exactly three numeric parts (`n.n.x`) for all mod versions, including tests. Never add a fourth number. Normally increment only the third (patch) number for a new version. Bump the patch once per push of new mod commits unless the owner specifies otherwise. A bump already included in that work counts.

For requested builds on the owner’s PC, use the local Collection guide for paths and checks. Routine validation and CI leave the live profile alone.

1. Check the remapped JAR’s ID, version, Minecraft target and dependencies. Archive every verified new JAR in `Erydon Files/JARs/Botanikos`. Preserve the outgoing JAR there before replacement. Verify each copy by SHA-256 and never overwrite a different build.
2. Install compatible test builds in CurseForge `1.20.1 v3/mods` by default with Minecraft closed, unless the owner requests a build only or another destination. Preserve other mods, worlds, settings and packs.
3. For installs, confirm exactly one active copy. Verify the archive and any installed copy against the build’s SHA-256. Then remove this task’s staging files and duplicate JARs in `build/libs`. Keep dependencies and unrelated outputs.

On Windows the archive is `%USERPROFILE%\Erydon Files\JARs\Botanikos` and the active folder is `%USERPROFILE%\curseforge\minecraft\Instances\1.20.1 v3\mods`. Reuse identical backups. Keep both files under distinct names if hashes differ. Stop before replacement if the backup cannot be verified. Report the installed version and archive location. Launch Minecraft only when requested.

## Collection block options

For every new or revised adjustable block, follow the existing Collection controls in this mod's `options` package. Check the owning block's established interactions first.

- In Creative, aim and press **J** for the target's settings. Use the one shared, remappable Block options binding and show its actual bound key in the item tooltip. Register through `OptionsClient` and the local `OptionPolicy`. Keep each mod usable alone. Avoid a second key registration or a dependency on another Collection mod.
- J on an adjustable Oikos light edits that fitting. **Shift + J** opens the Oikos switch designer. Oikos may also open the designer on plain J if there is no editable target. Give the target's owner first refusal, including when several mods are loaded.
- Preserve normal right-click use with an empty hand or a non-matching item. Where a block grows, place a matching piece on a valid face to extend or thicken it. Shift + right-click with a block normally places separately. Respect existing exceptions such as multi-face panelling, and keep buckets, tools and off-hand actions available.
- Debug Stick left-click selects a setting, right-click changes it and Shift reverses the cycle. Offer only valid, player-controlled choices. Derive connections, joins and other automatic properties from the world. Check placement, removal and Axiom bulk edits for connected blocks.
- Use the live, rotatable model preview. Edit a draft only. Reset previews defaults, Cancel or Escape discards, and Apply sends the change. Resolve the owner of multi-block builds. Recheck Creative access, reach, loaded target, original state and valid choices on the server before updating the owner and affected neighbours. Preserve existing survival interactions.
- Use `FamilyUi` and the mod's bundled Cinzel font throughout the options UI, including headings, values, buttons, tooltips and editable fields. Measure styled text. Match ERYDON's Glacium panel, Portorium controls, Nerium preview and owner branding. Keep keyboard focus, glyph fallback and readable compact layouts independent of resource packs.
- Test key remapping, solo and combined routing, valid choices, cancel/reset/apply and stale edits. Check compact and large GUI scales with a font and widget override such as Conquest. Update player help and tests with any new option.
