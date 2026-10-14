package com.acme.finance.spendctl.approvalchain.recorditem;

public final class AdaptiveApprovalChainAssignments {
    private AdaptiveApprovalChainAssignments() {}

    /** Starts a adaptive approval chain assignment in status requested. */
    public static AdaptiveApprovalChainAssignment newAdaptiveApprovalChainAssignment(String code, String name) {
        return new AdaptiveApprovalChainAssignment(
                code,
                name,
                "",
                "",
                "",
                "",
                0.0,
                0,
                0,
                0.0,
                0,
                AdaptiveApprovalChainAssignmentStatus.REQUESTED);
    }
}
