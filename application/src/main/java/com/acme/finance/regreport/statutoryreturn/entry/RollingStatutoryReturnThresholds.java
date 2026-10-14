package com.acme.finance.regreport.statutoryreturn.entry;

public final class RollingStatutoryReturnThresholds {
    private RollingStatutoryReturnThresholds() {}

    /** Starts a rolling statutory return threshold in status idle. */
    public static RollingStatutoryReturnThreshold newRollingStatutoryReturnThreshold(String code, String name) {
        return new RollingStatutoryReturnThreshold(
                code,
                name,
                0,
                0,
                "",
                0.0,
                0,
                0,
                0,
                "",
                0,
                RollingStatutoryReturnThresholdStatus.IDLE);
    }
}
