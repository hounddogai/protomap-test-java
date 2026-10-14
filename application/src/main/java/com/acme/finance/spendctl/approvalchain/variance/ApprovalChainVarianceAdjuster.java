package com.acme.finance.spendctl.approvalchain.variance;

/** One step of the approval chain variance calculation. */
public interface ApprovalChainVarianceAdjuster {
    String describe();

    double adjust(ApprovalChainVariance item, double value);
}
