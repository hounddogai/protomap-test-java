package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.List;

/** A rule a approval chain claim must pass. Check returns its problems, or none. */
public interface ApprovalChainClaimRule {
    List<String> check(ApprovalChainClaim item);
}
