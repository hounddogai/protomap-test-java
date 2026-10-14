package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalStatutoryReturnMetricWorkflows {
    private GlobalStatutoryReturnMetricWorkflows() {}

    public static GlobalStatutoryReturnMetricCoordinator newGlobalStatutoryReturnMetricCoordinator(GlobalStatutoryReturnMetricStore store, Clock clock) {
        return new GlobalStatutoryReturnMetricCoordinator(
                store,
                GlobalStatutoryReturnMetricRules.defaultGlobalStatutoryReturnMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
