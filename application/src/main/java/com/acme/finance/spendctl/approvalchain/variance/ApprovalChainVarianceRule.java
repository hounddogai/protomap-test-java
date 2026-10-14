package com.acme.finance.spendctl.approvalchain.variance;

import java.util.List;

/** A rule a approval chain variance must pass. Check returns its problems, or none. */
public interface ApprovalChainVarianceRule {
    List<String> check(ApprovalChainVariance item);
}
