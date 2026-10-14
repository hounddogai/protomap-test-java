package com.acme.finance.leasing.amortization.cycle;

public final class AmortizationCycles {
    private AmortizationCycles() {}

    /** Starts a amortization cycle in status requested. */
    public static AmortizationCycle newAmortizationCycle(String code, String name) {
        return new AmortizationCycle(code, name, "", 0.0, 0, 0, AmortizationCycleStatus.REQUESTED);
    }
}
