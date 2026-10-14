package com.acme.finance.spendctl.approvalchain.assignment;

/** One step of the approval chain summary calculation. */
public interface ApprovalChainSummaryAdjuster {
    String describe();

    double adjust(ApprovalChainSummary item, double value);
}
