package com.acme.finance.spendctl.approvalchain.batch;

/** One step of the approval chain bundle calculation. */
public interface ApprovalChainBundleAdjuster {
    String describe();

    double adjust(ApprovalChainBundle item, double value);
}
