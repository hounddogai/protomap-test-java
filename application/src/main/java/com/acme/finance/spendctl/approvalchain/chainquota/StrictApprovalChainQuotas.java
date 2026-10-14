package com.acme.finance.spendctl.approvalchain.chainquota;

public final class StrictApprovalChainQuotas {
    private StrictApprovalChainQuotas() {}

    /** Starts a strict approval chain quota in status planned. */
    public static StrictApprovalChainQuota newStrictApprovalChainQuota(String code, String title) {
        return new StrictApprovalChainQuota(
                code,
                title,
                0,
                false,
                0,
                0,
                "",
                0,
                "",
                "",
                StrictApprovalChainQuotaStatus.PLANNED);
    }
}
