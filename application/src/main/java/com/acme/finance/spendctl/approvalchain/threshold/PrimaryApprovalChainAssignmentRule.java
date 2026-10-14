package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;

/** A rule a primary approval chain assignment must pass. Check returns its problems, or none. */
public interface PrimaryApprovalChainAssignmentRule {
    List<String> check(PrimaryApprovalChainAssignment item);
}
