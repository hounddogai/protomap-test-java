package com.acme.finance.spendctl.approvalchain.estimate;

public final class TieredApprovalChainEstimates {
    private TieredApprovalChainEstimates() {}

    /** Starts a tiered approval chain estimate in status open. */
    public static TieredApprovalChainEstimate newTieredApprovalChainEstimate(String code, String title) {
        return new TieredApprovalChainEstimate(code, title, 0, 0.0, "", "", TieredApprovalChainEstimateStatus.OPEN);
    }
}
