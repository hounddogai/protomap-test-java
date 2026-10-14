package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDriverBaselineRules {
    private AdaptiveDriverBaselineRules() {}

    public static AdaptiveDriverBaselineValidator defaultAdaptiveDriverBaselineValidator() {
        return new AdaptiveDriverBaselineValidator(
                new ArrayList<>(List.of(
                        new AdaptiveDriverBaselineAllowedCodeRule(new ArrayList<>(List.of("legacy", "fallback"))),
                        new AdaptiveDriverBaselineRequiredCodeRule("adaptive driver baseline needs an entry"),
                        new AdaptiveDriverBaselineRequiredLabelRule("adaptive driver baseline needs a value"))));
    }
}
