package com.acme.finance.regreport.statutoryreturn.returnestimate;

public final class RollingStatutoryReturnEstimates {
    private RollingStatutoryReturnEstimates() {}

    /** Starts a rolling statutory return estimate in status proposed. */
    public static RollingStatutoryReturnEstimate newRollingStatutoryReturnEstimate(String code, String name) {
        return new RollingStatutoryReturnEstimate(
                code,
                name,
                "",
                "",
                "",
                0,
                false,
                RollingStatutoryReturnEstimateStatus.PROPOSED);
    }
}
