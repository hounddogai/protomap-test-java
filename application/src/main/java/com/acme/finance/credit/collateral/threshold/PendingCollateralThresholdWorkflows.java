package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingCollateralThresholdWorkflows {
    private PendingCollateralThresholdWorkflows() {}

    public static PendingCollateralThresholdService newPendingCollateralThresholdService(PendingCollateralThresholdStore store, Clock clock) {
        return new PendingCollateralThresholdService(
                store,
                PendingCollateralThresholdRules.defaultPendingCollateralThresholdValidator(),
                clock,
                new ArrayList<>(),
                PendingCollateralThresholdEngines.defaultPendingCollateralThresholdEngine());
    }
}
