package com.acme.finance.credit.covenant.tier;

public final class RollingCovenantThresholds {
    private RollingCovenantThresholds() {}

    /** Starts a rolling covenant threshold in status proposed. */
    public static RollingCovenantThreshold newRollingCovenantThreshold(String code, String label) {
        return new RollingCovenantThreshold(code, label, "", 0, 0, RollingCovenantThresholdStatus.PROPOSED);
    }
}
