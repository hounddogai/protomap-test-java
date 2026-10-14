package com.acme.finance.investor.allocation.allocationitem;

public final class AllocationScores {
    private AllocationScores() {}

    /** Starts a allocation score in status requested. */
    public static AllocationScore newAllocationScore(String code, String title) {
        return new AllocationScore(code, title, 0, "", "", AllocationScoreStatus.REQUESTED);
    }
}
