package com.acme.finance.regreport.statutoryreturn.cycle;

public final class ManualStatutoryReturnEstimates {
    private ManualStatutoryReturnEstimates() {}

    /** Starts a manual statutory return estimate in status idle. */
    public static ManualStatutoryReturnEstimate newManualStatutoryReturnEstimate(String code, String name) {
        return new ManualStatutoryReturnEstimate(
                code,
                name,
                0.0,
                "",
                0,
                "",
                "",
                0.0,
                0.0,
                0,
                ManualStatutoryReturnEstimateStatus.IDLE);
    }
}
