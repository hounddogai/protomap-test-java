package com.acme.finance.spendctl.approvalchain.overrideitem;

/** One step of the manual approval chain claim calculation. */
public interface ManualApprovalChainClaimStep {
    String describe();

    double adjust(ManualApprovalChainClaim item, double value);
}
