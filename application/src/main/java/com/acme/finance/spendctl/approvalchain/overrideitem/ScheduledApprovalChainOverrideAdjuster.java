package com.acme.finance.spendctl.approvalchain.overrideitem;

/** One step of the scheduled approval chain override calculation. */
public interface ScheduledApprovalChainOverrideAdjuster {
    String describe();

    double adjust(ScheduledApprovalChainOverride item, double value);
}
