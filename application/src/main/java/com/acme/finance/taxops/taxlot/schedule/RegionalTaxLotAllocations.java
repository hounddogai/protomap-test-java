package com.acme.finance.taxops.taxlot.schedule;

public final class RegionalTaxLotAllocations {
    private RegionalTaxLotAllocations() {}

    /** Starts a regional tax lot allocation in status new. */
    public static RegionalTaxLotAllocation newRegionalTaxLotAllocation(String code, String name) {
        return new RegionalTaxLotAllocation(code, name, 0, 0.0, 0, "", "", 0.0, RegionalTaxLotAllocationStatus.NEW);
    }
}
