package com.acme.finance.investor.fund.assignment;

public final class FundAssignments {
    private FundAssignments() {}

    /** Starts a fund assignment in status proposed. */
    public static FundAssignment newFundAssignment(String code, String label) {
        return new FundAssignment(code, label, false, 0.0, false, FundAssignmentStatus.PROPOSED);
    }
}
