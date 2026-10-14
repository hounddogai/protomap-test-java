package com.acme.finance.leasing.rightofuse.rollup;

public final class RightOfUseRollups {
    private RightOfUseRollups() {}

    /** Starts a right of use rollup in status idle. */
    public static RightOfUseRollup newRightOfUseRollup(String code, String label) {
        return new RightOfUseRollup(code, label, "", 0.0, 0, 0, "", 0, 0.0, 0.0, "", RightOfUseRollupStatus.IDLE);
    }
}
