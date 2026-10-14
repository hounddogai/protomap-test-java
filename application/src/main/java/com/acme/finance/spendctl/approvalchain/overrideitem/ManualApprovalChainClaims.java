package com.acme.finance.spendctl.approvalchain.overrideitem;

public final class ManualApprovalChainClaims {
    private ManualApprovalChainClaims() {}

    /** Starts a manual approval chain claim in status draft. */
    public static ManualApprovalChainClaim newManualApprovalChainClaim(String code, String name) {
        return new ManualApprovalChainClaim(code, name, "", 0, "", 0, 0.0, ManualApprovalChainClaimStatus.DRAFT);
    }
}
