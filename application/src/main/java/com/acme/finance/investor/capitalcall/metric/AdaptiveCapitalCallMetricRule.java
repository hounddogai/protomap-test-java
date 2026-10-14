package com.acme.finance.investor.capitalcall.metric;

import java.util.List;

/** A rule a adaptive capital call metric must pass. Check returns its problems, or none. */
public interface AdaptiveCapitalCallMetricRule {
    List<String> check(AdaptiveCapitalCallMetric item);
}
