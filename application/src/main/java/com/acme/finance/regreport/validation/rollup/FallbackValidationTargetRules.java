package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class FallbackValidationTargetRules {
    private FallbackValidationTargetRules() {}

    public static FallbackValidationTargetValidator defaultFallbackValidationTargetValidator() {
        return new FallbackValidationTargetValidator(
                new ArrayList<>(List.of(
                        new FallbackValidationTargetCodeLengthRule(86400),
                        new FallbackValidationTargetRequiredCodeRule("fallback validation target needs an entry"),
                        new FallbackValidationTargetCodePrefixRule("OPS"),
                        new FallbackValidationTargetActiveGuardRule(16),
                        new FallbackValidationTargetNameLengthRule(86400),
                        new FallbackValidationTargetRequiredNameRule("fallback validation target needs an entry"))));
    }
}
