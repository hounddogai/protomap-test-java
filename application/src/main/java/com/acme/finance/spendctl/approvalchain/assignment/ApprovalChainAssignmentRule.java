package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;

/** A rule a approval chain assignment must pass. Check returns its problems, or none. */
public interface ApprovalChainAssignmentRule {
    List<String> check(ApprovalChainAssignment item);
}
