package com.acme.finance.spendctl.approvalchain.threshold;

/** One step of the primary approval chain assignment calculation. */
public interface PrimaryApprovalChainAssignmentAdjuster {
    String describe();

    double adjust(PrimaryApprovalChainAssignment item, double value);
}
