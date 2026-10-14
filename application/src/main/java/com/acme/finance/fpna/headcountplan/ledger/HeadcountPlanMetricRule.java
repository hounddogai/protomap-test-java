package com.acme.finance.fpna.headcountplan.ledger;

import java.util.List;

/** A rule a headcount plan metric must pass. Check returns its problems, or none. */
public interface HeadcountPlanMetricRule {
    List<String> check(HeadcountPlanMetric item);
}
