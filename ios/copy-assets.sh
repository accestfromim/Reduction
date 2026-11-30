#!/usr/bin/env bash
set -euo pipefail

WEB="$SRCROOT/../plugin/standard/ui/resources"
HARNESS="$SRCROOT/../plugin/harness/resources/harness"
DEST="$TARGET_BUILD_DIR/$UNLOCALIZED_RESOURCES_FOLDER_PATH"
mkdir -p "$DEST/WebAssets" "$DEST/Harness"
for name in index.html css js vendor article; do
  /usr/bin/ditto "$WEB/$name" "$DEST/WebAssets/$name"
done
/usr/bin/ditto "$HARNESS" "$DEST/Harness"
cp "$SRCROOT/Resources/ios.js" "$SRCROOT/Resources/ios.css" "$DEST/WebAssets/"
