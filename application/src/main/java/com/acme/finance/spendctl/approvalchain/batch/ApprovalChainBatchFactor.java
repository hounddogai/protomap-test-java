package com.acme.finance.spendctl.approvalchain.batch;

/** One step of the approval chain batch calculation. */
public interface ApprovalChainBatchFactor {
    String describe();

    double adjust(ApprovalChainBatch item, double value);
}
