package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultTemplateEstimateWorkflows {
    private DefaultTemplateEstimateWorkflows() {}

    public static DefaultTemplateEstimateCoordinator newDefaultTemplateEstimateCoordinator(DefaultTemplateEstimateStore store, Clock clock) {
        return new DefaultTemplateEstimateCoordinator(
                store,
                DefaultTemplateEstimateRules.defaultDefaultTemplateEstimateValidator(),
                clock,
                new ArrayList<>(),
                DefaultTemplateEstimateEngines.defaultDefaultTemplateEstimateEngine());
    }
}
