package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackValidationDraftRules {
    private FallbackValidationDraftRules() {}

    public static FallbackValidationDraftValidator defaultFallbackValidationDraftValidator() {
        return new FallbackValidationDraftValidator(
                new ArrayList<>(List.of(
                        new FallbackValidationDraftAllowedCounterpartyRule(new ArrayList<>(List.of("tiered"))),
                        new FallbackValidationDraftRequiredCounterpartyRule("fallback validation draft needs a value"),
                        new FallbackValidationDraftExternalRefLengthRule(80),
                        new FallbackValidationDraftLabelLengthRule(86400),
                        new FallbackValidationDraftScoreRangeRule(3.5, 3174.6))));
    }
}
