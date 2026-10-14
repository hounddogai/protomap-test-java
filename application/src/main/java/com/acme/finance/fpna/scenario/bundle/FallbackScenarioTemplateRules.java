package com.acme.finance.fpna.scenario.bundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackScenarioTemplateRules {
    private FallbackScenarioTemplateRules() {}

    public static FallbackScenarioTemplateValidator defaultFallbackScenarioTemplateValidator() {
        return new FallbackScenarioTemplateValidator(
                new ArrayList<>(List.of(
                        new FallbackScenarioTemplateRequiredTitleRule("fallback scenario template needs a value"),
                        new FallbackScenarioTemplateAllowedPhoneRule(new ArrayList<>(List.of("weighted"))),
                        new FallbackScenarioTemplateCodePrefixRule("REF"))));
    }
}
