package com.acme.finance.spendctl.approvalchain.chainassignment;

/** One step of the approval chain policy calculation. */
public interface ApprovalChainPolicyFactor {
    String describe();

    double adjust(ApprovalChainPolicy item, double value);
}
