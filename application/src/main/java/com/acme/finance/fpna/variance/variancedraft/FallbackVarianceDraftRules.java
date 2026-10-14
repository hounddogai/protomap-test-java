package com.acme.finance.fpna.variance.variancedraft;

import java.util.ArrayList;
import java.util.List;

public final class FallbackVarianceDraftRules {
    private FallbackVarianceDraftRules() {}

    public static FallbackVarianceDraftValidator defaultFallbackVarianceDraftValidator() {
        return new FallbackVarianceDraftValidator(
                new ArrayList<>(List.of(
                        new FallbackVarianceDraftAllowedTitleRule(new ArrayList<>()),
                        new FallbackVarianceDraftRequiredTitleRule("fallback variance draft needs an entry"),
                        new FallbackVarianceDraftCounterpartyLengthRule(80),
                        new FallbackVarianceDraftRequiredCounterpartyRule("fallback variance draft needs a value"),
                        new FallbackVarianceDraftTitleLengthRule(1000),
                        new FallbackVarianceDraftCodePrefixRule("OPS"))));
    }
}
