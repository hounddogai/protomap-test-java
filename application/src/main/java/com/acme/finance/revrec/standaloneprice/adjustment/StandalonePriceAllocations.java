package com.acme.finance.revrec.standaloneprice.adjustment;

public final class StandalonePriceAllocations {
    private StandalonePriceAllocations() {}

    /** Starts a standalone price allocation in status proposed. */
    public static StandalonePriceAllocation newStandalonePriceAllocation(String code, String label) {
        return new StandalonePriceAllocation(code, label, 0, 0, 0, "", StandalonePriceAllocationStatus.PROPOSED);
    }
}
