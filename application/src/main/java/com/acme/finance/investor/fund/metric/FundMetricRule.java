package com.acme.finance.investor.fund.metric;

import java.util.List;

/** A rule a fund metric must pass. Check returns its problems, or none. */
public interface FundMetricRule {
    List<String> check(FundMetric item);
}
