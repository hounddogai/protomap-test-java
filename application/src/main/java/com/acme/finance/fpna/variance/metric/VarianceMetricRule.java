package com.acme.finance.fpna.variance.metric;

import java.util.List;

/** A rule a variance metric must pass. Check returns its problems, or none. */
public interface VarianceMetricRule {
    List<String> check(VarianceMetric item);
}
