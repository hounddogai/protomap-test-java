package com.acme.finance.regreport.statutoryreturn.threshold;

public final class StatutoryReturnThresholds {
    private StatutoryReturnThresholds() {}

    /** Starts a statutory return threshold in status proposed. */
    public static StatutoryReturnThreshold newStatutoryReturnThreshold(String code, String title) {
        return new StatutoryReturnThreshold(
                code,
                title,
                0,
                0,
                0.0,
                0,
                0.0,
                "",
                "",
                StatutoryReturnThresholdStatus.PROPOSED);
    }
}
