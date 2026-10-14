package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledCollateralScoreWorkflows {
    private ScheduledCollateralScoreWorkflows() {}

    public static ScheduledCollateralScoreService newScheduledCollateralScoreService(ScheduledCollateralScoreStore store, Clock clock) {
        return new ScheduledCollateralScoreService(
                store,
                ScheduledCollateralScoreRules.defaultScheduledCollateralScoreValidator(),
                clock,
                new ArrayList<>(),
                ScheduledCollateralScoreEngines.defaultScheduledCollateralScoreEngine());
    }
}
