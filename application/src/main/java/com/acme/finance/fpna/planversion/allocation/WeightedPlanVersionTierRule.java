package com.acme.finance.fpna.planversion.allocation;

import java.util.List;

/** A rule a weighted plan version tier must pass. Check returns its problems, or none. */
public interface WeightedPlanVersionTierRule {
    List<String> check(WeightedPlanVersionTier item);
}
