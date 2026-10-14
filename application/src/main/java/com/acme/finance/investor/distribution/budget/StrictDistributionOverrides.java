package com.acme.finance.investor.distribution.budget;

public final class StrictDistributionOverrides {
    private StrictDistributionOverrides() {}

    /** Starts a strict distribution override in status idle. */
    public static StrictDistributionOverride newStrictDistributionOverride(String code, String label) {
        return new StrictDistributionOverride(code, label, "", 0, 0.0, StrictDistributionOverrideStatus.IDLE);
    }
}
