package com.acme.finance.taxops.taxlot.cycle;

public final class TaxLotCycles {
    private TaxLotCycles() {}

    /** Starts a tax lot cycle in status created. */
    public static TaxLotCycle newTaxLotCycle(String code, String title) {
        return new TaxLotCycle(code, title, false, 0.0, 0.0, "", false, TaxLotCycleStatus.CREATED);
    }
}
