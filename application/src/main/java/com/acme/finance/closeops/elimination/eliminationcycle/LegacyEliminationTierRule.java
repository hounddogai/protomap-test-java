package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;

/** A rule a legacy elimination tier must pass. Check returns its problems, or none. */
public interface LegacyEliminationTierRule {
    List<String> check(LegacyEliminationTier item);
}
