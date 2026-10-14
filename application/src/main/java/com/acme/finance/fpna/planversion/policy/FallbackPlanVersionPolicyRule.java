package com.acme.finance.fpna.planversion.policy;

import java.util.List;

/** A rule a fallback plan version policy must pass. Check returns its problems, or none. */
public interface FallbackPlanVersionPolicyRule {
    List<String> check(FallbackPlanVersionPolicy item);
}
