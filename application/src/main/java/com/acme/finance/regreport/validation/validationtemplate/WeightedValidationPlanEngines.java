package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedValidationPlanEngines {
    private WeightedValidationPlanEngines() {}

    public static WeightedValidationPlanEngine defaultWeightedValidationPlanEngine(Registry flags) {
        return new WeightedValidationPlanEngine(
                new ArrayList<>(List.of(
                        new PercentWeightedValidationPlanAdjuster(7.9),
                        new FlaggedWeightedValidationPlanAdjuster(flags, "weighted-validation-plan-manual", 2.4),
                        new LabelWeightedValidationPlanAdjuster(
                                new HashMap<>(Map.of("retail", 0.97, "west", 0.9, "online", 0.72))))),
                new ArrayList<>(),
                4.2,
                49236.4);
    }
}
