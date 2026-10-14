package com.acme.finance.closeops.elimination.rule;

import java.util.List;

/** A rule a fallback elimination cycle must pass. Check returns its problems, or none. */
public interface FallbackEliminationCycleRule {
    List<String> check(FallbackEliminationCycle item);
}
