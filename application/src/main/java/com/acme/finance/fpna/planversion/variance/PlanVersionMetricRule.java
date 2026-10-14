package com.acme.finance.fpna.planversion.variance;

import java.util.List;

/** A rule a plan version metric must pass. Check returns its problems, or none. */
public interface PlanVersionMetricRule {
    List<String> check(PlanVersionMetric item);
}
