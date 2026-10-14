package com.acme.finance.spendctl.approvalchain.chainprofile;

public final class LegacyApprovalChainAllocations {
    private LegacyApprovalChainAllocations() {}

    /** Starts a legacy approval chain allocation in status draft. */
    public static LegacyApprovalChainAllocation newLegacyApprovalChainAllocation(String code, String name) {
        return new LegacyApprovalChainAllocation(
                code,
                name,
                0,
                0,
                "",
                false,
                "",
                "",
                LegacyApprovalChainAllocationStatus.DRAFT);
    }
}
