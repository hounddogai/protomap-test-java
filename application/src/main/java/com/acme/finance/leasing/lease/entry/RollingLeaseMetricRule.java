package com.acme.finance.leasing.lease.entry;

import java.util.List;

/** A rule a rolling lease metric must pass. Check returns its problems, or none. */
public interface RollingLeaseMetricRule {
    List<String> check(RollingLeaseMetric item);
}
