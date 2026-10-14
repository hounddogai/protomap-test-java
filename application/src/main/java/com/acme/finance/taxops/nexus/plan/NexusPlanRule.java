package com.acme.finance.taxops.nexus.plan;

import java.util.List;

/** A rule a nexus plan must pass. Check returns its problems, or none. */
public interface NexusPlanRule {
    List<String> check(NexusPlan item);
}
