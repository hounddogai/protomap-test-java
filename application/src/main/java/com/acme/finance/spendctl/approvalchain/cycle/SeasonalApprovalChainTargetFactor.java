package com.acme.finance.spendctl.approvalchain.cycle;

/** One step of the seasonal approval chain target calculation. */
public interface SeasonalApprovalChainTargetFactor {
    String describe();

    double adjust(SeasonalApprovalChainTarget item, double value);
}
