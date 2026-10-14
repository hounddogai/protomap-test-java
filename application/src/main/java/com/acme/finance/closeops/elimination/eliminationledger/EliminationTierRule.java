package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;

/** A rule a elimination tier must pass. Check returns its problems, or none. */
public interface EliminationTierRule {
    List<String> check(EliminationTier item);
}
