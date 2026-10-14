package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;

/** A rule a weighted approval chain claim must pass. Check returns its problems, or none. */
public interface WeightedApprovalChainClaimRule {
    List<String> check(WeightedApprovalChainClaim item);
}
