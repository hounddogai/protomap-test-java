package com.acme.finance.spendctl.approvalchain.batch;

/** One step of the approval chain mapping calculation. */
public interface ApprovalChainMappingModifier {
    String describe();

    double adjust(ApprovalChainMapping item, double value);
}
