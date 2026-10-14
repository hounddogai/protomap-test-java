package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.List;

/** A rule a capped approval chain summary must pass. Check returns its problems, or none. */
public interface CappedApprovalChainSummaryRule {
    List<String> check(CappedApprovalChainSummary item);
}
