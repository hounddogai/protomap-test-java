package com.acme.finance.leasing.rightofuse.proposal;

public final class RightOfUseMappings {
    private RightOfUseMappings() {}

    /** Starts a right of use mapping in status draft. */
    public static RightOfUseMapping newRightOfUseMapping(String code, String label) {
        return new RightOfUseMapping(code, label, "", 0.0, 0, RightOfUseMappingStatus.DRAFT);
    }
}
