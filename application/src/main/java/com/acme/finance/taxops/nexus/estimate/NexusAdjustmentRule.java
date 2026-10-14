package com.acme.finance.taxops.nexus.estimate;

import java.util.List;

/** A rule a nexus adjustment must pass. Check returns its problems, or none. */
public interface NexusAdjustmentRule {
    List<String> check(NexusAdjustment item);
}
