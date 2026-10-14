package com.acme.finance.spendctl.approvalchain.profile;

/** One step of the approval chain threshold calculation. */
public interface ApprovalChainThresholdAdjuster {
    String describe();

    double adjust(ApprovalChainThreshold item, double value);
}
