package com.acme.finance.taxops.provision.metric;

import java.util.List;

/** A rule a pending provision metric must pass. Check returns its problems, or none. */
public interface PendingProvisionMetricRule {
    List<String> check(PendingProvisionMetric item);
}
