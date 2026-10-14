package com.acme.finance.spendctl.approvalchain.estimate;

/** One step of the tiered approval chain estimate calculation. */
public interface TieredApprovalChainEstimateModifier {
    String describe();

    double adjust(TieredApprovalChainEstimate item, double value);
}
