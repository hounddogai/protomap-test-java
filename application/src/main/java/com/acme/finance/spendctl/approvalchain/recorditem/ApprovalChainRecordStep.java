package com.acme.finance.spendctl.approvalchain.recorditem;

/** One step of the approval chain record calculation. */
public interface ApprovalChainRecordStep {
    String describe();

    double adjust(ApprovalChainRecord item, double value);
}
