package com.acme.finance.spendctl.approvalchain.quota;

public final class GlobalApprovalChainAllocations {
    private GlobalApprovalChainAllocations() {}

    /** Starts a global approval chain allocation in status planned. */
    public static GlobalApprovalChainAllocation newGlobalApprovalChainAllocation(String code, String title) {
        return new GlobalApprovalChainAllocation(
                code,
                title,
                0.0,
                false,
                "",
                "",
                0,
                "",
                0.0,
                0.0,
                GlobalApprovalChainAllocationStatus.PLANNED);
    }
}
