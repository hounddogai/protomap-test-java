package com.acme.finance.spendctl.approvalchain.chainquota;

/** One step of the approval chain request calculation. */
public interface ApprovalChainRequestFactor {
    String describe();

    double adjust(ApprovalChainRequest item, double value);
}
