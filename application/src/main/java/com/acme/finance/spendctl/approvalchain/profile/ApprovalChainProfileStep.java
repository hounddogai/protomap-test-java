package com.acme.finance.spendctl.approvalchain.profile;

/** One step of the approval chain profile calculation. */
public interface ApprovalChainProfileStep {
    String describe();

    double adjust(ApprovalChainProfile item, double value);
}
