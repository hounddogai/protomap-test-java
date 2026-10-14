package com.acme.finance.spendctl.approvalchain.chainprofile;

/** One step of the seasonal approval chain plan calculation. */
public interface SeasonalApprovalChainPlanAdjuster {
    String describe();

    double adjust(SeasonalApprovalChainPlan item, double value);
}
