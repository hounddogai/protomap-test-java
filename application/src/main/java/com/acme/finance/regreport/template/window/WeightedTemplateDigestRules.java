package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public final class WeightedTemplateDigestRules {
    private WeightedTemplateDigestRules() {}

    public static WeightedTemplateDigestValidator defaultWeightedTemplateDigestValidator() {
        return new WeightedTemplateDigestValidator(
                new ArrayList<>(List.of(
                        new WeightedTemplateDigestRequiredTitleRule("weighted template digest needs a value"),
                        new WeightedTemplateDigestWeightRangeRule(2.1, 3814.7),
                        new WeightedTemplateDigestRequiredCodeRule("weighted template digest needs a value"),
                        new WeightedTemplateDigestAllowedTimezoneRule(new ArrayList<>(List.of("weighted", "legacy"))))));
    }
}
