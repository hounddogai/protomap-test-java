package com.acme.finance.investor.nav.threshold;

public final class WeightedNavThresholds {
    private WeightedNavThresholds() {}

    /** Starts a weighted nav threshold in status open. */
    public static WeightedNavThreshold newWeightedNavThreshold(String code, String label) {
        return new WeightedNavThreshold(code, label, "", 0, "", 0, 0.0, "", 0, 0, WeightedNavThresholdStatus.OPEN);
    }
}
