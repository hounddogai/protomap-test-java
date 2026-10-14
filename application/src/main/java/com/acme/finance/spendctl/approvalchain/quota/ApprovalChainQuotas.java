package com.acme.finance.spendctl.approvalchain.quota;

public final class ApprovalChainQuotas {
    private ApprovalChainQuotas() {}

    /** Starts a approval chain quota in status new. */
    public static ApprovalChainQuota newApprovalChainQuota(String code, String title) {
        return new ApprovalChainQuota(code, title, "", "", 0.0, 0.0, "", ApprovalChainQuotaStatus.NEW);
    }
}
