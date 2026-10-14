package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedTemplateBaselineWorkflows {
    private WeightedTemplateBaselineWorkflows() {}

    public static WeightedTemplateBaselineManager newWeightedTemplateBaselineManager(WeightedTemplateBaselineStore store, Clock clock) {
        return new WeightedTemplateBaselineManager(
                store,
                WeightedTemplateBaselineRules.defaultWeightedTemplateBaselineValidator(),
                clock,
                new ArrayList<>(),
                WeightedTemplateBaselineEngines.defaultWeightedTemplateBaselineEngine());
    }
}
