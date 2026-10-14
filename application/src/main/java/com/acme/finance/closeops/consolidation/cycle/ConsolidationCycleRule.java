package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;

/** A rule a consolidation cycle must pass. Check returns its problems, or none. */
public interface ConsolidationCycleRule {
    List<String> check(ConsolidationCycle item);
}
