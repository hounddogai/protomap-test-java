package com.acme.finance.spendctl.approvalchain.chainquota;

public final class TieredApprovalChainDrafts {
    private TieredApprovalChainDrafts() {}

    /** Starts a tiered approval chain draft in status created. */
    public static TieredApprovalChainDraft newTieredApprovalChainDraft(String code, String label) {
        return new TieredApprovalChainDraft(
                code,
                label,
                false,
                0.0,
                false,
                0.0,
                "",
                TieredApprovalChainDraftStatus.CREATED);
    }
}
