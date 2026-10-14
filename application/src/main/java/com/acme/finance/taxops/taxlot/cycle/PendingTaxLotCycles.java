package com.acme.finance.taxops.taxlot.cycle;

public final class PendingTaxLotCycles {
    private PendingTaxLotCycles() {}

    /** Starts a pending tax lot cycle in status created. */
    public static PendingTaxLotCycle newPendingTaxLotCycle(String code, String name) {
        return new PendingTaxLotCycle(code, name, false, "", "", 0, PendingTaxLotCycleStatus.CREATED);
    }
}
