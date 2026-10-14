package com.acme.finance.spendctl.approvalchain.assignment;

/** One step of the approval chain notice calculation. */
public interface ApprovalChainNoticeFactor {
    String describe();

    double adjust(ApprovalChainNotice item, double value);
}
