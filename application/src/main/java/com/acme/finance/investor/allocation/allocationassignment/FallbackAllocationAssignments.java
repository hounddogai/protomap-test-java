package com.acme.finance.investor.allocation.allocationassignment;

public final class FallbackAllocationAssignments {
    private FallbackAllocationAssignments() {}

    /** Starts a fallback allocation assignment in status proposed. */
    public static FallbackAllocationAssignment newFallbackAllocationAssignment(String code, String title) {
        return new FallbackAllocationAssignment(
                code,
                title,
                0,
                "",
                0.0,
                "",
                0.0,
                FallbackAllocationAssignmentStatus.PROPOSED);
    }
}
