package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.List;

/** A rule a approval chain estimate must pass. Check returns its problems, or none. */
public interface ApprovalChainEstimateRule {
    List<String> check(ApprovalChainEstimate item);
}
