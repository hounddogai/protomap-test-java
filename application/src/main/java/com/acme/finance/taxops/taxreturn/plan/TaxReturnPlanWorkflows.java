package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnPlanWorkflows {
    private TaxReturnPlanWorkflows() {}

    public static TaxReturnPlanService newTaxReturnPlanService(TaxReturnPlanStore store, Clock clock) {
        return new TaxReturnPlanService(
                store,
                TaxReturnPlanRules.defaultTaxReturnPlanValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnPlanEngines.defaultTaxReturnPlanEngine());
    }
}
