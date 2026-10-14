package com.acme.finance.fpna.headcountplan.planledger;

import java.util.List;

/** A rule a headcount plan policy must pass. Check returns its problems, or none. */
public interface HeadcountPlanPolicyRule {
    List<String> check(HeadcountPlanPolicy item);
}
