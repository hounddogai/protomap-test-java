package com.acme.finance.spendctl.approvalchain.recorditem;

/** One step of the adaptive approval chain assignment calculation. */
public interface AdaptiveApprovalChainAssignmentAdjuster {
    String describe();

    double adjust(AdaptiveApprovalChainAssignment item, double value);
}
