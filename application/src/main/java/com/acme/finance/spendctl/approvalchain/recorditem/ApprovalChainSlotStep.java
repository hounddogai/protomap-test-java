package com.acme.finance.spendctl.approvalchain.recorditem;

/** One step of the approval chain slot calculation. */
public interface ApprovalChainSlotStep {
    String describe();

    double adjust(ApprovalChainSlot item, double value);
}
