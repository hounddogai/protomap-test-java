package com.acme.finance.spendctl.approvalchain.checkpoint;

/** One step of the approval chain tier calculation. */
public interface ApprovalChainTierFactor {
    String describe();

    double adjust(ApprovalChainTier item, double value);
}
