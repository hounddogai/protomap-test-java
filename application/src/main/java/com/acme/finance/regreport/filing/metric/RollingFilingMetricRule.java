package com.acme.finance.regreport.filing.metric;

import java.util.List;

/** A rule a rolling filing metric must pass. Check returns its problems, or none. */
public interface RollingFilingMetricRule {
    List<String> check(RollingFilingMetric item);
}
