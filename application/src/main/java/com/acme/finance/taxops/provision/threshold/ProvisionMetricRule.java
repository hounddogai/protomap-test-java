package com.acme.finance.taxops.provision.threshold;

import java.util.List;

/** A rule a provision metric must pass. Check returns its problems, or none. */
public interface ProvisionMetricRule {
    List<String> check(ProvisionMetric item);
}
