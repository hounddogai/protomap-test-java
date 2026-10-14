package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanPolicyWorkflows {
    private HeadcountPlanPolicyWorkflows() {}

    public static HeadcountPlanPolicyCoordinator newHeadcountPlanPolicyCoordinator(HeadcountPlanPolicyStore store, Clock clock) {
        return new HeadcountPlanPolicyCoordinator(
                store,
                HeadcountPlanPolicyRules.defaultHeadcountPlanPolicyValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanPolicyEngines.defaultHeadcountPlanPolicyEngine());
    }
}
