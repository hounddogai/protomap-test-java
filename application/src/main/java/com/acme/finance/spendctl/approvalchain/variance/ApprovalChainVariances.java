package com.acme.finance.spendctl.approvalchain.variance;

public final class ApprovalChainVariances {
    private ApprovalChainVariances() {}

    /** Starts a approval chain variance in status planned. */
    public static ApprovalChainVariance newApprovalChainVariance(String code, String name) {
        return new ApprovalChainVariance(code, name, "", "", 0.0, "", 0, "", ApprovalChainVarianceStatus.PLANNED);
    }
}
