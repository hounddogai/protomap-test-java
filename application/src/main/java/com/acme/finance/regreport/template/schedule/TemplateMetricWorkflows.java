package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateMetricWorkflows {
    private TemplateMetricWorkflows() {}

    public static TemplateMetricDesk newTemplateMetricDesk(TemplateMetricStore store, Clock clock, Registry flags) {
        return new TemplateMetricDesk(
                store,
                TemplateMetricRules.defaultTemplateMetricValidator(),
                clock,
                new ArrayList<>(),
                TemplateMetricEngines.defaultTemplateMetricEngine(flags));
    }
}
