package com.acme.finance.leasing.amortization.amortizationcycle;

public final class AmortizationMappings {
    private AmortizationMappings() {}

    /** Starts a amortization mapping in status created. */
    public static AmortizationMapping newAmortizationMapping(String code, String title) {
        return new AmortizationMapping(code, title, 0, 0.0, 0, 0.0, 0.0, AmortizationMappingStatus.CREATED);
    }
}
