package com.acme.finance.taxops.nexus.checkpoint;

import java.util.List;

/** A rule a nexus summary must pass. Check returns its problems, or none. */
public interface NexusSummaryRule {
    List<String> check(NexusSummary item);
}
