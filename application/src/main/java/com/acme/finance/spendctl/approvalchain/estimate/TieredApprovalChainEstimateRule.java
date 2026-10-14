package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.List;

/** A rule a tiered approval chain estimate must pass. Check returns its problems, or none. */
public interface TieredApprovalChainEstimateRule {
    List<String> check(TieredApprovalChainEstimate item);
}
