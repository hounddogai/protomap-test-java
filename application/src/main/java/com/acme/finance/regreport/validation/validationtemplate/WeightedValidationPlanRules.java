package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public final class WeightedValidationPlanRules {
    private WeightedValidationPlanRules() {}

    public static WeightedValidationPlanValidator defaultWeightedValidationPlanValidator() {
        return new WeightedValidationPlanValidator(
                new ArrayList<>(List.of(
                        new WeightedValidationPlanFloorValueRangeRule(0.5, 2883.6),
                        new WeightedValidationPlanAllowedLabelRule(new ArrayList<>(List.of("fallback"))),
                        new WeightedValidationPlanRequiredLabelRule("weighted validation plan needs an entry"))));
    }
}
