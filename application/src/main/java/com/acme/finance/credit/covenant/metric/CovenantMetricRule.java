package com.acme.finance.credit.covenant.metric;

import java.util.List;

/** A rule a covenant metric must pass. Check returns its problems, or none. */
public interface CovenantMetricRule {
    List<String> check(CovenantMetric item);
}
