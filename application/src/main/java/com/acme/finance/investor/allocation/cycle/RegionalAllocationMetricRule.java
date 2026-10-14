package com.acme.finance.investor.allocation.cycle;

import java.util.List;

/** A rule a regional allocation metric must pass. Check returns its problems, or none. */
public interface RegionalAllocationMetricRule {
    List<String> check(RegionalAllocationMetric item);
}
