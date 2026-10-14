package com.acme.finance.spendctl.approvalchain.chainoverride;

/** One step of the approval chain milestone calculation. */
public interface ApprovalChainMilestoneAdjuster {
    String describe();

    double adjust(ApprovalChainMilestone item, double value);
}
