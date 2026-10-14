package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;

/** A rule a adaptive approval chain assignment must pass. Check returns its problems, or none. */
public interface AdaptiveApprovalChainAssignmentRule {
    List<String> check(AdaptiveApprovalChainAssignment item);
}
