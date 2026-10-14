package com.acme.finance.spendctl.approvalchain.snapshot;

/** One step of the approval chain group calculation. */
public interface ApprovalChainGroupFactor {
    String describe();

    double adjust(ApprovalChainGroup item, double value);
}
