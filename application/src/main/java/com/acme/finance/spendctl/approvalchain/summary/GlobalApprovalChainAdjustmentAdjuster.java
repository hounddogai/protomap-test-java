package com.acme.finance.spendctl.approvalchain.summary;

/** One step of the global approval chain adjustment calculation. */
public interface GlobalApprovalChainAdjustmentAdjuster {
    String describe();

    double adjust(GlobalApprovalChainAdjustment item, double value);
}
