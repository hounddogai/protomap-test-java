package com.acme.finance.leasing.amortization.draft;

public final class AmortizationThresholds {
    private AmortizationThresholds() {}

    /** Starts a amortization threshold in status open. */
    public static AmortizationThreshold newAmortizationThreshold(String code, String name) {
        return new AmortizationThreshold(code, name, 0, 0.0, "", 0, "", AmortizationThresholdStatus.OPEN);
    }
}
