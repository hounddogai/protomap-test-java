package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingStandalonePriceScoreWorkflows {
    private RollingStandalonePriceScoreWorkflows() {}

    public static RollingStandalonePriceScoreService newRollingStandalonePriceScoreService(RollingStandalonePriceScoreStore store, Clock clock) {
        return new RollingStandalonePriceScoreService(
                store,
                RollingStandalonePriceScoreRules.defaultRollingStandalonePriceScoreValidator(),
                clock,
                new ArrayList<>(),
                RollingStandalonePriceScoreEngines.defaultRollingStandalonePriceScoreEngine());
    }
}
