package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;

/** A rule a pending headcount plan policy must pass. Check returns its problems, or none. */
public interface PendingHeadcountPlanPolicyRule {
    List<String> check(PendingHeadcountPlanPolicy item);
}
