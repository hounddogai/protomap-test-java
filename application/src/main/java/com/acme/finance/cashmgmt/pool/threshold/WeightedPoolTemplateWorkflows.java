package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedPoolTemplateWorkflows {
    private WeightedPoolTemplateWorkflows() {}

    public static WeightedPoolTemplateWorkflow newWeightedPoolTemplateWorkflow(WeightedPoolTemplateStore store, Clock clock, Registry flags) {
        return new WeightedPoolTemplateWorkflow(
                store,
                WeightedPoolTemplateRules.defaultWeightedPoolTemplateValidator(),
                clock,
                new ArrayList<>(),
                WeightedPoolTemplateEngines.defaultWeightedPoolTemplateEngine(flags));
    }
}
