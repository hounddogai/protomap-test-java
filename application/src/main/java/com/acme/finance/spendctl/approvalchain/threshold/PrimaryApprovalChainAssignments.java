package com.acme.finance.spendctl.approvalchain.threshold;

public final class PrimaryApprovalChainAssignments {
    private PrimaryApprovalChainAssignments() {}

    /** Starts a primary approval chain assignment in status open. */
    public static PrimaryApprovalChainAssignment newPrimaryApprovalChainAssignment(String code, String label) {
        return new PrimaryApprovalChainAssignment(code, label, 0, 0, "", PrimaryApprovalChainAssignmentStatus.OPEN);
    }
}
