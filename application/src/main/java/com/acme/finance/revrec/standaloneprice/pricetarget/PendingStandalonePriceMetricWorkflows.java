package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingStandalonePriceMetricWorkflows {
    private PendingStandalonePriceMetricWorkflows() {}

    public static PendingStandalonePriceMetricDesk newPendingStandalonePriceMetricDesk(PendingStandalonePriceMetricStore store, Clock clock, Registry flags) {
        return new PendingStandalonePriceMetricDesk(
                store,
                PendingStandalonePriceMetricRules.defaultPendingStandalonePriceMetricValidator(),
                clock,
                new ArrayList<>(),
                PendingStandalonePriceMetricEngines.defaultPendingStandalonePriceMetricEngine(flags));
    }
}
