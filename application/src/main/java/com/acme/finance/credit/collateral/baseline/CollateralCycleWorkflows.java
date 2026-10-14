package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CollateralCycleWorkflows {
    private CollateralCycleWorkflows() {}

    public static CollateralCycleWorkflow newCollateralCycleWorkflow(CollateralCycleStore store, Clock clock, Registry flags) {
        return new CollateralCycleWorkflow(
                store,
                CollateralCycleRules.defaultCollateralCycleValidator(),
                clock,
                new ArrayList<>(),
                CollateralCycleEngines.defaultCollateralCycleEngine(flags));
    }
}
