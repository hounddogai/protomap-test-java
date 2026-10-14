package com.acme.finance.regreport.statutoryreturn.template;

public final class StatutoryReturnAllocations {
    private StatutoryReturnAllocations() {}

    /** Starts a statutory return allocation in status draft. */
    public static StatutoryReturnAllocation newStatutoryReturnAllocation(String code, String label) {
        return new StatutoryReturnAllocation(code, label, 0, "", 0, "", StatutoryReturnAllocationStatus.DRAFT);
    }
}
