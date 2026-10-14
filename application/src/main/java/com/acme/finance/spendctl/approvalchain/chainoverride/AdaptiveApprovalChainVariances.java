package com.acme.finance.spendctl.approvalchain.chainoverride;

public final class AdaptiveApprovalChainVariances {
    private AdaptiveApprovalChainVariances() {}

    /** Starts a adaptive approval chain variance in status draft. */
    public static AdaptiveApprovalChainVariance newAdaptiveApprovalChainVariance(String code, String label) {
        return new AdaptiveApprovalChainVariance(
                code,
                label,
                0.0,
                0,
                "",
                0.0,
                AdaptiveApprovalChainVarianceStatus.DRAFT);
    }
}
