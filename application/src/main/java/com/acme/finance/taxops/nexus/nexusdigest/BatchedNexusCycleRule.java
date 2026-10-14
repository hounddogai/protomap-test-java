package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;

/** A rule a batched nexus cycle must pass. Check returns its problems, or none. */
public interface BatchedNexusCycleRule {
    List<String> check(BatchedNexusCycle item);
}
