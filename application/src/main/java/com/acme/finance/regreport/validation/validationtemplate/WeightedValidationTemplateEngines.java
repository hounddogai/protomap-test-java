package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedValidationTemplateEngines {
    private WeightedValidationTemplateEngines() {}

    public static WeightedValidationTemplateEngine defaultWeightedValidationTemplateEngine(Registry flags) {
        return new WeightedValidationTemplateEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedValidationTemplateAdjuster(flags, "weighted-validation-template-global", -5.4),
                        new MinimumWeightedValidationTemplateAdjuster(38.3),
                        new CapWeightedValidationTemplateAdjuster(12319.0))),
                new ArrayList<>(),
                1.1,
                96286.2);
    }
}
