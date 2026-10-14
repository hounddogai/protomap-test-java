package com.acme.finance.leasing.rightofuse.draft;

public final class RightOfUseDrafts {
    private RightOfUseDrafts() {}

    /** Starts a right of use draft in status idle. */
    public static RightOfUseDraft newRightOfUseDraft(String code, String name) {
        return new RightOfUseDraft(code, name, 0, "", "", 0, 0, "", 0.0, 0, 0.0, RightOfUseDraftStatus.IDLE);
    }
}
