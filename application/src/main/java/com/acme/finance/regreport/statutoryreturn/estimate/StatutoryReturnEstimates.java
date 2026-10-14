package com.acme.finance.regreport.statutoryreturn.estimate;

public final class StatutoryReturnEstimates {
    private StatutoryReturnEstimates() {}

    /** Starts a statutory return estimate in status open. */
    public static StatutoryReturnEstimate newStatutoryReturnEstimate(String code, String name) {
        return new StatutoryReturnEstimate(
                code,
                name,
                "",
                0.0,
                0.0,
                0.0,
                "",
                0.0,
                "",
                StatutoryReturnEstimateStatus.OPEN);
    }
}
