package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.List;

/** A rule a consolidation tier must pass. Check returns its problems, or none. */
public interface ConsolidationTierRule {
    List<String> check(ConsolidationTier item);
}
