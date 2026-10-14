package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledSpendLimitMetricWorkflows {
    private ScheduledSpendLimitMetricWorkflows() {}

    public static ScheduledSpendLimitMetricCoordinator newScheduledSpendLimitMetricCoordinator(ScheduledSpendLimitMetricStore store, Clock clock) {
        return new ScheduledSpendLimitMetricCoordinator(
                store,
                ScheduledSpendLimitMetricRules.defaultScheduledSpendLimitMetricValidator(),
                clock,
                new ArrayList<>(),
                ScheduledSpendLimitMetricEngines.defaultScheduledSpendLimitMetricEngine());
    }
}
