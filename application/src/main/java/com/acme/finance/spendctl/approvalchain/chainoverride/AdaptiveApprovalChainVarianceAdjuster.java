package com.acme.finance.spendctl.approvalchain.chainoverride;

/** One step of the adaptive approval chain variance calculation. */
public interface AdaptiveApprovalChainVarianceAdjuster {
    String describe();

    double adjust(AdaptiveApprovalChainVariance item, double value);
}
