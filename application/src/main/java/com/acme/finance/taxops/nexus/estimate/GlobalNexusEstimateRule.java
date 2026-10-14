package com.acme.finance.taxops.nexus.estimate;

import java.util.List;

/** A rule a global nexus estimate must pass. Check returns its problems, or none. */
public interface GlobalNexusEstimateRule {
    List<String> check(GlobalNexusEstimate item);
}
