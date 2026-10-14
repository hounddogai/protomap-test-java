package com.acme.finance.fpna.headcountplan.tier;

import java.util.List;

/** A rule a headcount plan tier must pass. Check returns its problems, or none. */
public interface HeadcountPlanTierRule {
    List<String> check(HeadcountPlanTier item);
}
