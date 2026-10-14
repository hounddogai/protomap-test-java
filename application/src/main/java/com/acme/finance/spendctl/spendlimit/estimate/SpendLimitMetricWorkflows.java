package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitMetricWorkflows {
    private SpendLimitMetricWorkflows() {}

    public static SpendLimitMetricWorkflow newSpendLimitMetricWorkflow(SpendLimitMetricStore store, Clock clock) {
        return new SpendLimitMetricWorkflow(
                store,
                SpendLimitMetricRules.defaultSpendLimitMetricValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitMetricEngines.defaultSpendLimitMetricEngine());
    }
}
