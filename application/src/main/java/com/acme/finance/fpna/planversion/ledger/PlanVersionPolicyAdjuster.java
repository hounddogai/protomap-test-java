package com.acme.finance.fpna.planversion.ledger;

/** One step of the plan version policy calculation. */
public interface PlanVersionPolicyAdjuster {
    String describe();

    double adjust(PlanVersionPolicy item, double value);
}
