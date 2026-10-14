package com.acme.finance.fpna.planversion.item;

import java.util.List;

/** A rule a plan version tier must pass. Check returns its problems, or none. */
public interface PlanVersionTierRule {
    List<String> check(PlanVersionTier item);
}
