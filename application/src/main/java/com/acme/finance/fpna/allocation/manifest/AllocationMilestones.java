package com.acme.finance.fpna.allocation.manifest;

public final class AllocationMilestones {
    private AllocationMilestones() {}

    /** Starts a allocation milestone in status created. */
    public static AllocationMilestone newAllocationMilestone(String code, String label) {
        return new AllocationMilestone(code, label, "", "", 0, 0.0, 0, "", 0, 0, AllocationMilestoneStatus.CREATED);
    }
}
