package com.acme.finance.investor.allocation.metric;

import java.util.List;

/** A rule a allocation metric must pass. Check returns its problems, or none. */
public interface AllocationMetricRule {
    List<String> check(AllocationMetric item);
}
