package com.acme.finance.spendctl.approvalchain.chainquota;

public final class CappedApprovalChainSummaries {
    private CappedApprovalChainSummaries() {}

    /** Starts a capped approval chain summary in status planned. */
    public static CappedApprovalChainSummary newCappedApprovalChainSummary(String code, String title) {
        return new CappedApprovalChainSummary(code, title, 0, false, 0, CappedApprovalChainSummaryStatus.PLANNED);
    }
}
