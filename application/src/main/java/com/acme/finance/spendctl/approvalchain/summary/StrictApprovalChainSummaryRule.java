package com.acme.finance.spendctl.approvalchain.summary;

import java.util.List;

/** A rule a strict approval chain summary must pass. Check returns its problems, or none. */
public interface StrictApprovalChainSummaryRule {
    List<String> check(StrictApprovalChainSummary item);
}
