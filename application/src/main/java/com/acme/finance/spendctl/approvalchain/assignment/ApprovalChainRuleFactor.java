package com.acme.finance.spendctl.approvalchain.assignment;

/** One step of the approval chain rule calculation. */
public interface ApprovalChainRuleFactor {
    String describe();

    double adjust(ApprovalChainRule item, double value);
}
