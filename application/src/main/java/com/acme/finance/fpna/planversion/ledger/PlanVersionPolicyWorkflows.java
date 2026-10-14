package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionPolicyWorkflows {
    private PlanVersionPolicyWorkflows() {}

    public static PlanVersionPolicyDesk newPlanVersionPolicyDesk(PlanVersionPolicyStore store, Clock clock) {
        return new PlanVersionPolicyDesk(
                store,
                PlanVersionPolicyRules.defaultPlanVersionPolicyValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionPolicyEngines.defaultPlanVersionPolicyEngine());
    }
}
