package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.List;

/** A rule a statutory return metric must pass. Check returns its problems, or none. */
public interface StatutoryReturnMetricRule {
    List<String> check(StatutoryReturnMetric item);
}
