package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;

/** A rule a headcount plan claim must pass. Check returns its problems, or none. */
public interface HeadcountPlanClaimRule {
    List<String> check(HeadcountPlanClaim item);
}
