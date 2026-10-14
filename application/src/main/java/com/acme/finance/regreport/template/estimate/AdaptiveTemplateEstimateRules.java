package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveTemplateEstimateRules {
    private AdaptiveTemplateEstimateRules() {}

    public static AdaptiveTemplateEstimateValidator defaultAdaptiveTemplateEstimateValidator() {
        return new AdaptiveTemplateEstimateValidator(
                new ArrayList<>(List.of(
                        new AdaptiveTemplateEstimateCodeLengthRule(1000),
                        new AdaptiveTemplateEstimateRequiredCodeRule("adaptive template estimate needs this field"),
                        new AdaptiveTemplateEstimateInterestRateRangeRule(3.5, 2303.3),
                        new AdaptiveTemplateEstimateRequiredOwnerIdRule("adaptive template estimate needs this field"),
                        new AdaptiveTemplateEstimateNameLengthRule(1000),
                        new AdaptiveTemplateEstimateCodePrefixRule("REF"))));
    }
}
