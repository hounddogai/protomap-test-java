package com.acme.finance.investor.allocation.assignment;

public final class AllocationAssignments {
    private AllocationAssignments() {}

    /** Starts a allocation assignment in status open. */
    public static AllocationAssignment newAllocationAssignment(String code, String title) {
        return new AllocationAssignment(code, title, "", 0.0, 0, "", "", 0.0, AllocationAssignmentStatus.OPEN);
    }
}
