package com.acme.finance.leasing.amortization.amortizationcycle;

public final class DefaultAmortizationCycles {
    private DefaultAmortizationCycles() {}

    /** Starts a default amortization cycle in status idle. */
    public static DefaultAmortizationCycle newDefaultAmortizationCycle(String code, String name) {
        return new DefaultAmortizationCycle(code, name, "", "", 0.0, 0.0, "", 0.0, DefaultAmortizationCycleStatus.IDLE);
    }
}
