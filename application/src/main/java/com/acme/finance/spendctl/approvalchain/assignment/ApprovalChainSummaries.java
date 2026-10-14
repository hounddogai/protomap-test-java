package com.acme.finance.spendctl.approvalchain.assignment;

public final class ApprovalChainSummaries {
    private ApprovalChainSummaries() {}

    /** Starts a approval chain summary in status idle. */
    public static ApprovalChainSummary newApprovalChainSummary(String code, String label) {
        return new ApprovalChainSummary(code, label, "", "", 0, 0, "", 0, ApprovalChainSummaryStatus.IDLE);
    }
}
