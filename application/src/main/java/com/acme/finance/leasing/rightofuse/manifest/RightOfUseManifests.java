package com.acme.finance.leasing.rightofuse.manifest;

public final class RightOfUseManifests {
    private RightOfUseManifests() {}

    /** Starts a right of use manifest in status open. */
    public static RightOfUseManifest newRightOfUseManifest(String code, String title) {
        return new RightOfUseManifest(code, title, 0.0, false, "", RightOfUseManifestStatus.OPEN);
    }
}
