package com.acme.finance.taxops.taxlot.bundle;

import java.util.HashMap;

public final class TaxLotAllocations {
    private TaxLotAllocations() {}

    /** Starts a tax lot allocation in status created. */
    public static TaxLotAllocation newTaxLotAllocation(String code, String name) {
        return new TaxLotAllocation(code, name, "", "", new HashMap<>(), "", 0.0, TaxLotAllocationStatus.CREATED);
    }
}
