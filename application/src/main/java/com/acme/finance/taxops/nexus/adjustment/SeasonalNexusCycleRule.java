package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;

/** A rule a seasonal nexus cycle must pass. Check returns its problems, or none. */
public interface SeasonalNexusCycleRule {
    List<String> check(SeasonalNexusCycle item);
}
