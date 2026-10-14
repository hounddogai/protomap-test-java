package com.acme.finance.regreport.filing.rule;

import java.util.List;

/** A rule a filing metric must pass. Check returns its problems, or none. */
public interface FilingMetricRule {
    List<String> check(FilingMetric item);
}
