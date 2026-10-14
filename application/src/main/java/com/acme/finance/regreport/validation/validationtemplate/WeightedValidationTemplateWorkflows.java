package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedValidationTemplateWorkflows {
    private WeightedValidationTemplateWorkflows() {}

    public static WeightedValidationTemplateWorkflow newWeightedValidationTemplateWorkflow(WeightedValidationTemplateStore store, Clock clock, Registry flags) {
        return new WeightedValidationTemplateWorkflow(
                store,
                WeightedValidationTemplateRules.defaultWeightedValidationTemplateValidator(),
                clock,
                new ArrayList<>(),
                WeightedValidationTemplateEngines.defaultWeightedValidationTemplateEngine(flags));
    }
}
