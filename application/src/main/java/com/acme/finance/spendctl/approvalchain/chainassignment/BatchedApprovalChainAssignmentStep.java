package com.acme.finance.spendctl.approvalchain.chainassignment;

/** One step of the batched approval chain assignment calculation. */
public interface BatchedApprovalChainAssignmentStep {
    String describe();

    double adjust(BatchedApprovalChainAssignment item, double value);
}
