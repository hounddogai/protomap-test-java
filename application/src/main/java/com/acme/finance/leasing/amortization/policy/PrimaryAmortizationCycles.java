package com.acme.finance.leasing.amortization.policy;

public final class PrimaryAmortizationCycles {
    private PrimaryAmortizationCycles() {}

    /** Starts a primary amortization cycle in status created. */
    public static PrimaryAmortizationCycle newPrimaryAmortizationCycle(String code, String title) {
        return new PrimaryAmortizationCycle(
                code,
                title,
                0,
                "",
                0,
                0.0,
                false,
                0.0,
                PrimaryAmortizationCycleStatus.CREATED);
    }
}
