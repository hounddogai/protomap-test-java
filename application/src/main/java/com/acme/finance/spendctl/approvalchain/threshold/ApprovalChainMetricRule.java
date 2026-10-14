package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;

/** A rule a approval chain metric must pass. Check returns its problems, or none. */
public interface ApprovalChainMetricRule {
    List<String> check(ApprovalChainMetric item);
}
