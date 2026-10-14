package com.acme.finance.investor.fund.assignment;

import java.util.List;

/** A rule a batched fund metric must pass. Check returns its problems, or none. */
public interface BatchedFundMetricRule {
    List<String> check(BatchedFundMetric item);
}
