package com.acme.finance.spendctl.approvalchain.forecast;

public final class ApprovalChainClaims {
    private ApprovalChainClaims() {}

    /** Starts a approval chain claim in status proposed. */
    public static ApprovalChainClaim newApprovalChainClaim(String code, String label) {
        return new ApprovalChainClaim(code, label, "", 0, false, "", ApprovalChainClaimStatus.PROPOSED);
    }
}
