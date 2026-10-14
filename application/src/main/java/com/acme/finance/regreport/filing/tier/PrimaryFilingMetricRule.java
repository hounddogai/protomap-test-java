package com.acme.finance.regreport.filing.tier;

import java.util.List;

/** A rule a primary filing metric must pass. Check returns its problems, or none. */
public interface PrimaryFilingMetricRule {
    List<String> check(PrimaryFilingMetric item);
}
