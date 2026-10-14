package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StandalonePriceDigestWorkflows {
    private StandalonePriceDigestWorkflows() {}

    public static StandalonePriceDigestWorkflow newStandalonePriceDigestWorkflow(StandalonePriceDigestStore store, Clock clock, Registry flags) {
        return new StandalonePriceDigestWorkflow(
                store,
                StandalonePriceDigestRules.defaultStandalonePriceDigestValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceDigestEngines.defaultStandalonePriceDigestEngine(flags));
    }
}
