package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.HashMap;

public final class ApprovalChainAssignments {
    private ApprovalChainAssignments() {}

    /** Starts a approval chain assignment in status requested. */
    public static ApprovalChainAssignment newApprovalChainAssignment(String code, String title) {
        return new ApprovalChainAssignment(
                code,
                title,
                "",
                0.0,
                new HashMap<>(),
                "",
                ApprovalChainAssignmentStatus.REQUESTED);
    }
}
