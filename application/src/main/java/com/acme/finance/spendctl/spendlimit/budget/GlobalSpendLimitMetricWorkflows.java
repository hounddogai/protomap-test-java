package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalSpendLimitMetricWorkflows {
    private GlobalSpendLimitMetricWorkflows() {}

    public static GlobalSpendLimitMetricWorkflow newGlobalSpendLimitMetricWorkflow(GlobalSpendLimitMetricStore store, Clock clock, Registry flags) {
        return new GlobalSpendLimitMetricWorkflow(
                store,
                GlobalSpendLimitMetricRules.defaultGlobalSpendLimitMetricValidator(),
                clock,
                new ArrayList<>(),
                GlobalSpendLimitMetricEngines.defaultGlobalSpendLimitMetricEngine(flags));
    }
}
