package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;

/** A rule a weighted right of use metric must pass. Check returns its problems, or none. */
public interface WeightedRightOfUseMetricRule {
    List<String> check(WeightedRightOfUseMetric item);
}
