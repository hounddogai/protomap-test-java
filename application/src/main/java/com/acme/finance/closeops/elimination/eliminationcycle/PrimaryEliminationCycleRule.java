package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;

/** A rule a primary elimination cycle must pass. Check returns its problems, or none. */
public interface PrimaryEliminationCycleRule {
    List<String> check(PrimaryEliminationCycle item);
}
