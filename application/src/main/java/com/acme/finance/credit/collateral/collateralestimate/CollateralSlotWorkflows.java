package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralSlotWorkflows {
    private CollateralSlotWorkflows() {}

    public static CollateralSlotWorkflow newCollateralSlotWorkflow(CollateralSlotStore store, Clock clock) {
        return new CollateralSlotWorkflow(
                store,
                CollateralSlotRules.defaultCollateralSlotValidator(),
                clock,
                new ArrayList<>(),
                CollateralSlotEngines.defaultCollateralSlotEngine());
    }
}
