package com.acme.finance.spendctl.approvalchain.estimate;

/** One step of the scheduled approval chain profile calculation. */
public interface ScheduledApprovalChainProfileModifier {
    String describe();

    double adjust(ScheduledApprovalChainProfile item, double value);
}
