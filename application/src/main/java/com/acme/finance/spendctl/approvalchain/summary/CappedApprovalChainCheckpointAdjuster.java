package com.acme.finance.spendctl.approvalchain.summary;

/** One step of the capped approval chain checkpoint calculation. */
public interface CappedApprovalChainCheckpointAdjuster {
    String describe();

    double adjust(CappedApprovalChainCheckpoint item, double value);
}
