package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;

/** A rule a approval chain summary must pass. Check returns its problems, or none. */
public interface ApprovalChainSummaryRule {
    List<String> check(ApprovalChainSummary item);
}
