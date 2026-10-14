package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StandalonePriceSummaryWorkflows {
    private StandalonePriceSummaryWorkflows() {}

    public static StandalonePriceSummaryManager newStandalonePriceSummaryManager(StandalonePriceSummaryStore store, Clock clock, Registry flags) {
        return new StandalonePriceSummaryManager(
                store,
                StandalonePriceSummaryRules.defaultStandalonePriceSummaryValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceSummaryEngines.defaultStandalonePriceSummaryEngine(flags));
    }
}
