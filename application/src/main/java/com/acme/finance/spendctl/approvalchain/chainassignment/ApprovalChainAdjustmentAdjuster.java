package com.acme.finance.spendctl.approvalchain.chainassignment;

/** One step of the approval chain adjustment calculation. */
public interface ApprovalChainAdjustmentAdjuster {
    String describe();

    double adjust(ApprovalChainAdjustment item, double value);
}
