package com.acme.finance.leasing.rightofuse.useplan;

public final class RightOfUseEstimates {
    private RightOfUseEstimates() {}

    /** Starts a right of use estimate in status requested. */
    public static RightOfUseEstimate newRightOfUseEstimate(String code, String title) {
        return new RightOfUseEstimate(
                code,
                title,
                0,
                "",
                "",
                0.0,
                0,
                false,
                "",
                "",
                RightOfUseEstimateStatus.REQUESTED);
    }
}
