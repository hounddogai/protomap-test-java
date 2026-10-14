package com.acme.finance.leasing.amortization.amortizationsummary;

public final class WeightedAmortizationOverrides {
    private WeightedAmortizationOverrides() {}

    /** Starts a weighted amortization override in status idle. */
    public static WeightedAmortizationOverride newWeightedAmortizationOverride(String code, String label) {
        return new WeightedAmortizationOverride(code, label, "", 0, 0.0, WeightedAmortizationOverrideStatus.IDLE);
    }
}
