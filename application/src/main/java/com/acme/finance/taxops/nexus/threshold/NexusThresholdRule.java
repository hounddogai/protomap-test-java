package com.acme.finance.taxops.nexus.threshold;

import java.util.List;

/** A rule a nexus threshold must pass. Check returns its problems, or none. */
public interface NexusThresholdRule {
    List<String> check(NexusThreshold item);
}
