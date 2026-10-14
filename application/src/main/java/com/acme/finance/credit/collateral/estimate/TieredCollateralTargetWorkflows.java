package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredCollateralTargetWorkflows {
    private TieredCollateralTargetWorkflows() {}

    public static TieredCollateralTargetCoordinator newTieredCollateralTargetCoordinator(TieredCollateralTargetStore store, Clock clock) {
        return new TieredCollateralTargetCoordinator(
                store,
                TieredCollateralTargetRules.defaultTieredCollateralTargetValidator(),
                clock,
                new ArrayList<>(),
                TieredCollateralTargetEngines.defaultTieredCollateralTargetEngine());
    }
}
