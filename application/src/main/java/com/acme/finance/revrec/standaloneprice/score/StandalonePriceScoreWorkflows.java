package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StandalonePriceScoreWorkflows {
    private StandalonePriceScoreWorkflows() {}

    public static StandalonePriceScoreWorkflow newStandalonePriceScoreWorkflow(StandalonePriceScoreStore store, Clock clock, Registry flags) {
        return new StandalonePriceScoreWorkflow(
                store,
                StandalonePriceScoreRules.defaultStandalonePriceScoreValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceScoreEngines.defaultStandalonePriceScoreEngine(flags));
    }
}
