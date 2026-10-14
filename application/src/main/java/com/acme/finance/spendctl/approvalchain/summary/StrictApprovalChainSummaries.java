package com.acme.finance.spendctl.approvalchain.summary;

public final class StrictApprovalChainSummaries {
    private StrictApprovalChainSummaries() {}

    /** Starts a strict approval chain summary in status created. */
    public static StrictApprovalChainSummary newStrictApprovalChainSummary(String code, String title) {
        return new StrictApprovalChainSummary(
                code,
                title,
                0,
                0.0,
                "",
                "",
                "",
                "",
                StrictApprovalChainSummaryStatus.CREATED);
    }
}
