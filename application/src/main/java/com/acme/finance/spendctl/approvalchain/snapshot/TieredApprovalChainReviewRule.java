package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.List;

/** A rule a tiered approval chain review must pass. Check returns its problems, or none. */
public interface TieredApprovalChainReviewRule {
    List<String> check(TieredApprovalChainReview item);
}
