package com.acme.finance.leasing.rightofuse.preference;

public final class PrimaryRightOfUseManifests {
    private PrimaryRightOfUseManifests() {}

    /** Starts a primary right of use manifest in status created. */
    public static PrimaryRightOfUseManifest newPrimaryRightOfUseManifest(String code, String title) {
        return new PrimaryRightOfUseManifest(
                code,
                title,
                0,
                0,
                0,
                "",
                0,
                0,
                0,
                PrimaryRightOfUseManifestStatus.CREATED);
    }
}
