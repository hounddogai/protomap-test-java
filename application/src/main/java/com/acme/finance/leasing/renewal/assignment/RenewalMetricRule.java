package com.acme.finance.leasing.renewal.assignment;

import java.util.List;

/** A rule a renewal metric must pass. Check returns its problems, or none. */
public interface RenewalMetricRule {
    List<String> check(RenewalMetric item);
}
