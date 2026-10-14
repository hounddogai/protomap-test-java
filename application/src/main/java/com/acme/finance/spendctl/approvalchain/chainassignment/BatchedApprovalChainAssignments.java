package com.acme.finance.spendctl.approvalchain.chainassignment;

public final class BatchedApprovalChainAssignments {
    private BatchedApprovalChainAssignments() {}

    /** Starts a batched approval chain assignment in status planned. */
    public static BatchedApprovalChainAssignment newBatchedApprovalChainAssignment(String code, String name) {
        return new BatchedApprovalChainAssignment(
                code,
                name,
                0,
                "",
                false,
                0,
                "",
                0,
                "",
                "",
                BatchedApprovalChainAssignmentStatus.PLANNED);
    }
}
