package com.acme.finance.spendctl.approvalchain.summary;

/** One step of the strict approval chain summary calculation. */
public interface StrictApprovalChainSummaryStep {
    String describe();

    double adjust(StrictApprovalChainSummary item, double value);
}
