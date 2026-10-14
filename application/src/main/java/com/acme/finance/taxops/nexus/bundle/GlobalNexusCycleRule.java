package com.acme.finance.taxops.nexus.bundle;

import java.util.List;

/** A rule a global nexus cycle must pass. Check returns its problems, or none. */
public interface GlobalNexusCycleRule {
    List<String> check(GlobalNexusCycle item);
}
