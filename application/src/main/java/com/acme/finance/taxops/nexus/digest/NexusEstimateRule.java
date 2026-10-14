package com.acme.finance.taxops.nexus.digest;

import java.util.List;

/** A rule a nexus estimate must pass. Check returns its problems, or none. */
public interface NexusEstimateRule {
    List<String> check(NexusEstimate item);
}
