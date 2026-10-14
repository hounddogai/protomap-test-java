package com.acme.finance.investor.fund.batch;

public final class PendingFundAssignments {
    private PendingFundAssignments() {}

    /** Starts a pending fund assignment in status new. */
    public static PendingFundAssignment newPendingFundAssignment(String code, String label) {
        return new PendingFundAssignment(code, label, 0, 0, "", 0, PendingFundAssignmentStatus.NEW);
    }
}
