package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingFilingMetricWorkflows {
    private RollingFilingMetricWorkflows() {}

    public static RollingFilingMetricService newRollingFilingMetricService(RollingFilingMetricStore store, Clock clock) {
        return new RollingFilingMetricService(
                store,
                RollingFilingMetricRules.defaultRollingFilingMetricValidator(),
                clock,
                new ArrayList<>(),
                RollingFilingMetricEngines.defaultRollingFilingMetricEngine());
    }
}
