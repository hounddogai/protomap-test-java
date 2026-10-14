package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotPlanWorkflows {
    private TaxLotPlanWorkflows() {}

    public static TaxLotPlanCoordinator newTaxLotPlanCoordinator(TaxLotPlanStore store, Clock clock) {
        return new TaxLotPlanCoordinator(
                store,
                TaxLotPlanRules.defaultTaxLotPlanValidator(),
                clock,
                new ArrayList<>(),
                TaxLotPlanEngines.defaultTaxLotPlanEngine());
    }
}
