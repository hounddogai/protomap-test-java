package com.acme.finance.leasing.amortization.overrideitem;

public final class AmortizationOverrides {
    private AmortizationOverrides() {}

    /** Starts a amortization override in status requested. */
    public static AmortizationOverride newAmortizationOverride(String code, String label) {
        return new AmortizationOverride(code, label, "", 0, "", "", 0.0, 0.0, AmortizationOverrideStatus.REQUESTED);
    }
}
