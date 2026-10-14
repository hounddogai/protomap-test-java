package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultTemplateMetricWorkflows {
    private DefaultTemplateMetricWorkflows() {}

    public static DefaultTemplateMetricService newDefaultTemplateMetricService(DefaultTemplateMetricStore store, Clock clock, Registry flags) {
        return new DefaultTemplateMetricService(
                store,
                DefaultTemplateMetricRules.defaultDefaultTemplateMetricValidator(),
                clock,
                new ArrayList<>(),
                DefaultTemplateMetricEngines.defaultDefaultTemplateMetricEngine(flags));
    }
}
