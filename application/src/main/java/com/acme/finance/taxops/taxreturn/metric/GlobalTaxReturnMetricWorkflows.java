package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalTaxReturnMetricWorkflows {
    private GlobalTaxReturnMetricWorkflows() {}

    public static GlobalTaxReturnMetricDesk newGlobalTaxReturnMetricDesk(GlobalTaxReturnMetricStore store, Clock clock) {
        return new GlobalTaxReturnMetricDesk(
                store,
                GlobalTaxReturnMetricRules.defaultGlobalTaxReturnMetricValidator(),
                clock,
                new ArrayList<>(),
                GlobalTaxReturnMetricEngines.defaultGlobalTaxReturnMetricEngine());
    }
}
