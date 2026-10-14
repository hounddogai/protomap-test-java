package com.acme.finance.leasing.rightofuse.manifest;

/** How screens and exports show a right of use manifest. */
public record RightOfUseManifestView(
        String code,
        String titleText,
        String minimum,
        String visible,
        String locale,
        String statusLabel) {}
