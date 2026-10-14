package com.acme.finance.cashmgmt.cashposition.digest;

public final class CashPositionAllocations {
    private CashPositionAllocations() {}

    /** Starts a cash position allocation in status requested. */
    public static CashPositionAllocation newCashPositionAllocation(String code, String label) {
        return new CashPositionAllocation(code, label, "", "", "", "", "", 0, CashPositionAllocationStatus.REQUESTED);
    }
}
