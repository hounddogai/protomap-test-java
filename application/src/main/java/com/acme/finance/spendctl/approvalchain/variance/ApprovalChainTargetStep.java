package com.acme.finance.spendctl.approvalchain.variance;

/** One step of the approval chain target calculation. */
public interface ApprovalChainTargetStep {
    String describe();

    double adjust(ApprovalChainTarget item, double value);
}
