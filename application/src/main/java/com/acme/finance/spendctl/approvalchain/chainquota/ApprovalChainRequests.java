package com.acme.finance.spendctl.approvalchain.chainquota;

public final class ApprovalChainRequests {
    private ApprovalChainRequests() {}

    /** Starts a approval chain request in status planned. */
    public static ApprovalChainRequest newApprovalChainRequest(String code, String title) {
        return new ApprovalChainRequest(code, title, "", 0.0, 0.0, ApprovalChainRequestStatus.PLANNED);
    }
}
