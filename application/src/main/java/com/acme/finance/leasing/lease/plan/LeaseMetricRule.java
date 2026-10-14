package com.acme.finance.leasing.lease.plan;

import java.util.List;

/** A rule a lease metric must pass. Check returns its problems, or none. */
public interface LeaseMetricRule {
    List<String> check(LeaseMetric item);
}
