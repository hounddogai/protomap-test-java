package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralTargetWorkflows {
    private CollateralTargetWorkflows() {}

    public static CollateralTargetWorkflow newCollateralTargetWorkflow(CollateralTargetStore store, Clock clock) {
        return new CollateralTargetWorkflow(
                store,
                CollateralTargetRules.defaultCollateralTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
