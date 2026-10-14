package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;

/** A rule a default headcount plan claim must pass. Check returns its problems, or none. */
public interface DefaultHeadcountPlanClaimRule {
    List<String> check(DefaultHeadcountPlanClaim item);
}
