package com.acme.finance.spendctl.approvalchain.request;

public final class CappedApprovalChainRequests {
    private CappedApprovalChainRequests() {}

    /** Starts a capped approval chain request in status draft. */
    public static CappedApprovalChainRequest newCappedApprovalChainRequest(String code, String label) {
        return new CappedApprovalChainRequest(
                code,
                label,
                0,
                0.0,
                "",
                "",
                false,
                "",
                "",
                CappedApprovalChainRequestStatus.DRAFT);
    }
}
