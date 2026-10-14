package com.acme.finance.spendctl.approvalchain.profile;

public final class ApprovalChainAllocations {
    private ApprovalChainAllocations() {}

    /** Starts a approval chain allocation in status proposed. */
    public static ApprovalChainAllocation newApprovalChainAllocation(String code, String title) {
        return new ApprovalChainAllocation(
                code,
                title,
                0.0,
                0,
                "",
                0.0,
                "",
                "",
                ApprovalChainAllocationStatus.PROPOSED);
    }
}
