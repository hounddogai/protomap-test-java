package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryStandalonePriceScoreWorkflows {
    private PrimaryStandalonePriceScoreWorkflows() {}

    public static PrimaryStandalonePriceScoreWorkflow newPrimaryStandalonePriceScoreWorkflow(PrimaryStandalonePriceScoreStore store, Clock clock, Registry flags) {
        return new PrimaryStandalonePriceScoreWorkflow(
                store,
                PrimaryStandalonePriceScoreRules.defaultPrimaryStandalonePriceScoreValidator(),
                clock,
                new ArrayList<>(),
                PrimaryStandalonePriceScoreEngines.defaultPrimaryStandalonePriceScoreEngine(flags));
    }
}
