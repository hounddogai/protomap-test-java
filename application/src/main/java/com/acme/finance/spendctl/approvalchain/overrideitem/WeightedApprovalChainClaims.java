package com.acme.finance.spendctl.approvalchain.overrideitem;

public final class WeightedApprovalChainClaims {
    private WeightedApprovalChainClaims() {}

    /** Starts a weighted approval chain claim in status draft. */
    public static WeightedApprovalChainClaim newWeightedApprovalChainClaim(String code, String title) {
        return new WeightedApprovalChainClaim(
                code,
                title,
                0,
                false,
                false,
                "",
                0.0,
                "",
                WeightedApprovalChainClaimStatus.DRAFT);
    }
}
