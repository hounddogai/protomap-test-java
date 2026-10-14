package com.acme.finance.spendctl.approvalchain.chainassignment;

/** One step of the approval chain override calculation. */
public interface ApprovalChainOverrideFactor {
    String describe();

    double adjust(ApprovalChainOverride item, double value);
}
