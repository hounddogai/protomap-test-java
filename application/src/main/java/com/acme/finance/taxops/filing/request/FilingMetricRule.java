package com.acme.finance.taxops.filing.request;

import java.util.List;

/** A rule a filing metric must pass. Check returns its problems, or none. */
public interface FilingMetricRule {
    List<String> check(FilingMetric item);
}
