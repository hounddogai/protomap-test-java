package com.acme.finance.taxops.nexus.bundle;

import java.util.List;

/** A rule a nexus cycle must pass. Check returns its problems, or none. */
public interface NexusCycleRule {
    List<String> check(NexusCycle item);
}
