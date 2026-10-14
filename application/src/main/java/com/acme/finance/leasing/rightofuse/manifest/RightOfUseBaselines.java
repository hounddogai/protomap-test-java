package com.acme.finance.leasing.rightofuse.manifest;

public final class RightOfUseBaselines {
    private RightOfUseBaselines() {}

    /** Starts a right of use baseline in status created. */
    public static RightOfUseBaseline newRightOfUseBaseline(String code, String name) {
        return new RightOfUseBaseline(code, name, 0.0, 0.0, "", "", 0.0, 0, RightOfUseBaselineStatus.CREATED);
    }
}
