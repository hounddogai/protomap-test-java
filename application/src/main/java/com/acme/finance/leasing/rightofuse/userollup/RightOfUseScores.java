package com.acme.finance.leasing.rightofuse.userollup;

public final class RightOfUseScores {
    private RightOfUseScores() {}

    /** Starts a right of use score in status draft. */
    public static RightOfUseScore newRightOfUseScore(String code, String name) {
        return new RightOfUseScore(code, name, 0.0, 0.0, "", "", "", RightOfUseScoreStatus.DRAFT);
    }
}
