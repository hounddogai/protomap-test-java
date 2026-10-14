package com.acme.finance.leasing.rightofuse.segment;

public final class RightOfUseVariances {
    private RightOfUseVariances() {}

    /** Starts a right of use variance in status open. */
    public static RightOfUseVariance newRightOfUseVariance(String code, String title) {
        return new RightOfUseVariance(code, title, "", "", 0.0, "", RightOfUseVarianceStatus.OPEN);
    }
}
