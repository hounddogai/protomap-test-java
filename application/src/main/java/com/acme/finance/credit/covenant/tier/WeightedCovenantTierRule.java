package com.acme.finance.credit.covenant.tier;

import java.util.List;

/** A rule a weighted covenant tier must pass. Check returns its problems, or none. */
public interface WeightedCovenantTierRule {
    List<String> check(WeightedCovenantTier item);
}
