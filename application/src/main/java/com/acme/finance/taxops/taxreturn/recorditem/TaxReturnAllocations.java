package com.acme.finance.taxops.taxreturn.recorditem;

public final class TaxReturnAllocations {
    private TaxReturnAllocations() {}

    /** Starts a tax return allocation in status created. */
    public static TaxReturnAllocation newTaxReturnAllocation(String code, String label) {
        return new TaxReturnAllocation(code, label, 0.0, 0, 0, "", 0, TaxReturnAllocationStatus.CREATED);
    }
}
