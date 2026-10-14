package com.acme.finance.taxops.nexus.threshold;

import java.util.List;

/** A rule a default nexus threshold must pass. Check returns its problems, or none. */
public interface DefaultNexusThresholdRule {
    List<String> check(DefaultNexusThreshold item);
}
