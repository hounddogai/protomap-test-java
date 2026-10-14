package com.acme.finance.taxops.withholding.withholdingreview;

public final class WithholdingCycles {
    private WithholdingCycles() {}

    /** Starts a withholding cycle in status proposed. */
    public static WithholdingCycle newWithholdingCycle(String code, String label) {
        return new WithholdingCycle(code, label, 0, "", "", WithholdingCycleStatus.PROPOSED);
    }
}
