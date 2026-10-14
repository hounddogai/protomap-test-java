package com.acme.finance.spendctl.approvalchain.request;

/** One step of the approval chain schedule calculation. */
public interface ApprovalChainScheduleFactor {
    String describe();

    double adjust(ApprovalChainSchedule item, double value);
}
