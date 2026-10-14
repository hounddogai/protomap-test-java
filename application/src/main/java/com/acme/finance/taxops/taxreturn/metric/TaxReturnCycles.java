package com.acme.finance.taxops.taxreturn.metric;

public final class TaxReturnCycles {
    private TaxReturnCycles() {}

    /** Starts a tax return cycle in status draft. */
    public static TaxReturnCycle newTaxReturnCycle(String code, String title) {
        return new TaxReturnCycle(code, title, 0.0, "", 0.0, TaxReturnCycleStatus.DRAFT);
    }
}
