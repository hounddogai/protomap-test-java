package com.acme.finance.closeops.elimination.cycle;

import java.util.List;

/** A rule a elimination cycle must pass. Check returns its problems, or none. */
public interface EliminationCycleRule {
    List<String> check(EliminationCycle item);
}
