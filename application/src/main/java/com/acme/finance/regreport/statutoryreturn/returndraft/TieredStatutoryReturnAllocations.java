package com.acme.finance.regreport.statutoryreturn.returndraft;

public final class TieredStatutoryReturnAllocations {
    private TieredStatutoryReturnAllocations() {}

    /** Starts a tiered statutory return allocation in status new. */
    public static TieredStatutoryReturnAllocation newTieredStatutoryReturnAllocation(String code, String title) {
        return new TieredStatutoryReturnAllocation(
                code,
                title,
                0.0,
                "",
                "",
                0.0,
                0.0,
                0,
                TieredStatutoryReturnAllocationStatus.NEW);
    }
}
