package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalCollateralCycleWorkflows {
    private RegionalCollateralCycleWorkflows() {}

    public static RegionalCollateralCycleWorkflow newRegionalCollateralCycleWorkflow(RegionalCollateralCycleStore store, Clock clock) {
        return new RegionalCollateralCycleWorkflow(
                store,
                RegionalCollateralCycleRules.defaultRegionalCollateralCycleValidator(),
                clock,
                new ArrayList<>(),
                RegionalCollateralCycleEngines.defaultRegionalCollateralCycleEngine());
    }
}
