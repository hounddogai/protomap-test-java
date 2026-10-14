package com.acme.finance.credit.covenant.threshold;

public final class StrictCovenantThresholds {
    private StrictCovenantThresholds() {}

    /** Starts a strict covenant threshold in status created. */
    public static StrictCovenantThreshold newStrictCovenantThreshold(String code, String name) {
        return new StrictCovenantThreshold(code, name, "", 0, "", StrictCovenantThresholdStatus.CREATED);
    }
}
