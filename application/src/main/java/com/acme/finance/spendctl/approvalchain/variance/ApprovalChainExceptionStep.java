package com.acme.finance.spendctl.approvalchain.variance;

/** One step of the approval chain exception calculation. */
public interface ApprovalChainExceptionStep {
    String describe();

    double adjust(ApprovalChainException item, double value);
}
