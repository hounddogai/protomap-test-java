package com.acme.finance.spendctl.approvalchain.summary;

public final class ApprovalChainDrafts {
    private ApprovalChainDrafts() {}

    /** Starts a approval chain draft in status planned. */
    public static ApprovalChainDraft newApprovalChainDraft(String code, String title) {
        return new ApprovalChainDraft(code, title, "", 0.0, 0, 0, 0, "", 0.0, ApprovalChainDraftStatus.PLANNED);
    }
}
