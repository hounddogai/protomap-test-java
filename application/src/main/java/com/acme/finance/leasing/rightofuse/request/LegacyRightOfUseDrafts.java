package com.acme.finance.leasing.rightofuse.request;

public final class LegacyRightOfUseDrafts {
    private LegacyRightOfUseDrafts() {}

    /** Starts a legacy right of use draft in status requested. */
    public static LegacyRightOfUseDraft newLegacyRightOfUseDraft(String code, String title) {
        return new LegacyRightOfUseDraft(
                code,
                title,
                0,
                "",
                0,
                0.0,
                0.0,
                0.0,
                "",
                "",
                LegacyRightOfUseDraftStatus.REQUESTED);
    }
}
