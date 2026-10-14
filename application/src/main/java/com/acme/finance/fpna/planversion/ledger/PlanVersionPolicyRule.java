package com.acme.finance.fpna.planversion.ledger;

import java.util.List;

/** A rule a plan version policy must pass. Check returns its problems, or none. */
public interface PlanVersionPolicyRule {
    List<String> check(PlanVersionPolicy item);
}
