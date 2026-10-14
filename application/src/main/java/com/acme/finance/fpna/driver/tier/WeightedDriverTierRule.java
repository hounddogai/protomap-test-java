package com.acme.finance.fpna.driver.tier;

import java.util.List;

/** A rule a weighted driver tier must pass. Check returns its problems, or none. */
public interface WeightedDriverTierRule {
    List<String> check(WeightedDriverTier item);
}
