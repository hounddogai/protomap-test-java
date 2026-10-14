package com.acme.finance.spendctl.approvalchain.recorditem;

/** One step of the approval chain plan calculation. */
public interface ApprovalChainPlanModifier {
    String describe();

    double adjust(ApprovalChainPlan item, double value);
}
