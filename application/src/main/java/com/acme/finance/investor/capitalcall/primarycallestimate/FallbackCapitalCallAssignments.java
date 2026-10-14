package com.acme.finance.investor.capitalcall.primarycallestimate;

public final class FallbackCapitalCallAssignments {
    private FallbackCapitalCallAssignments() {}

    /** Starts a fallback capital call assignment in status open. */
    public static FallbackCapitalCallAssignment newFallbackCapitalCallAssignment(String code, String title) {
        return new FallbackCapitalCallAssignment(
                code,
                title,
                0,
                0,
                0.0,
                0,
                0,
                FallbackCapitalCallAssignmentStatus.OPEN);
    }
}
