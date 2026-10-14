package com.acme.finance.fpna.headcountplan.target;

import java.util.List;

/** A rule a regional headcount plan tier must pass. Check returns its problems, or none. */
public interface RegionalHeadcountPlanTierRule {
    List<String> check(RegionalHeadcountPlanTier item);
}
