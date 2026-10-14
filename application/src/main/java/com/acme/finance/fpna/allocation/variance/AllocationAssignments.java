package com.acme.finance.fpna.allocation.variance;

public final class AllocationAssignments {
    private AllocationAssignments() {}

    /** Starts a allocation assignment in status planned. */
    public static AllocationAssignment newAllocationAssignment(String code, String label) {
        return new AllocationAssignment(code, label, 0, "", 0.0, 0.0, 0, AllocationAssignmentStatus.PLANNED);
    }
}
