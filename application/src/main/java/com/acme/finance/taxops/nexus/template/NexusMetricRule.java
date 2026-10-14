package com.acme.finance.taxops.nexus.template;

import java.util.List;

/** A rule a nexus metric must pass. Check returns its problems, or none. */
public interface NexusMetricRule {
    List<String> check(NexusMetric item);
}
