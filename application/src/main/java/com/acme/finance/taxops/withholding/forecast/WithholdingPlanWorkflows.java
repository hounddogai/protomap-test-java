package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingPlanWorkflows {
    private WithholdingPlanWorkflows() {}

    public static WithholdingPlanManager newWithholdingPlanManager(WithholdingPlanStore store, Clock clock) {
        return new WithholdingPlanManager(
                store,
                WithholdingPlanRules.defaultWithholdingPlanValidator(),
                clock,
                new ArrayList<>());
    }
}
