package com.acme.finance.credit.covenant.allocation;

public final class CovenantAllocations {
    private CovenantAllocations() {}

    /** Starts a covenant allocation in status requested. */
    public static CovenantAllocation newCovenantAllocation(String code, String label) {
        return new CovenantAllocation(
                code,
                label,
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                0,
                "",
                0,
                CovenantAllocationStatus.REQUESTED);
    }
}
