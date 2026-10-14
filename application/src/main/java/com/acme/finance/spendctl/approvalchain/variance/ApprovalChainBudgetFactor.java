package com.acme.finance.spendctl.approvalchain.variance;

/** One step of the approval chain budget calculation. */
public interface ApprovalChainBudgetFactor {
    String describe();

    double adjust(ApprovalChainBudget item, double value);
}
