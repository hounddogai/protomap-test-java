package com.acme.finance.investor.allocation.claim;

public final class AllocationMilestones {
    private AllocationMilestones() {}

    /** Starts a allocation milestone in status requested. */
    public static AllocationMilestone newAllocationMilestone(String code, String title) {
        return new AllocationMilestone(code, title, "", "", "", 0, AllocationMilestoneStatus.REQUESTED);
    }
}
