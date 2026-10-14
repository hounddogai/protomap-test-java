package com.acme.finance.taxops.nexus.metric;

import java.util.List;

/** A rule a lenient nexus metric must pass. Check returns its problems, or none. */
public interface LenientNexusMetricRule {
    List<String> check(LenientNexusMetric item);
}
