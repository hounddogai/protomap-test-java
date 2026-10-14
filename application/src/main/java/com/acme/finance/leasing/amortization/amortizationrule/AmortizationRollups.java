package com.acme.finance.leasing.amortization.amortizationrule;

public final class AmortizationRollups {
    private AmortizationRollups() {}

    /** Starts a amortization rollup in status draft. */
    public static AmortizationRollup newAmortizationRollup(String code, String name) {
        return new AmortizationRollup(code, name, 0, 0.0, 0, AmortizationRollupStatus.DRAFT);
    }
}
