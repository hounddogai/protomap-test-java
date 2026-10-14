package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.List;

/** A rule a batched approval chain assignment must pass. Check returns its problems, or none. */
public interface BatchedApprovalChainAssignmentRule {
    List<String> check(BatchedApprovalChainAssignment item);
}
