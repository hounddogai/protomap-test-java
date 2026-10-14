package com.acme.finance.spendctl.approvalchain.overrideitem;

/** One step of the weighted approval chain claim calculation. */
public interface WeightedApprovalChainClaimFactor {
    String describe();

    double adjust(WeightedApprovalChainClaim item, double value);
}
