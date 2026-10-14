package com.acme.finance.closeops.consolidation.metric;

import java.util.List;

/** A rule a consolidation metric must pass. Check returns its problems, or none. */
public interface ConsolidationMetricRule {
    List<String> check(ConsolidationMetric item);
}
