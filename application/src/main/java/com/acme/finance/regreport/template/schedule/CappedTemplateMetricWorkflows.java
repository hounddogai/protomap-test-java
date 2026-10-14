package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedTemplateMetricWorkflows {
    private CappedTemplateMetricWorkflows() {}

    public static CappedTemplateMetricManager newCappedTemplateMetricManager(CappedTemplateMetricStore store, Clock clock) {
        return new CappedTemplateMetricManager(
                store,
                CappedTemplateMetricRules.defaultCappedTemplateMetricValidator(),
                clock,
                new ArrayList<>(),
                CappedTemplateMetricEngines.defaultCappedTemplateMetricEngine());
    }
}
