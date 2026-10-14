package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;

public final class StrictValidationScoreRules {
    private StrictValidationScoreRules() {}

    public static StrictValidationScoreValidator defaultStrictValidationScoreValidator() {
        return new StrictValidationScoreValidator(
                new ArrayList<>(List.of(
                        new StrictValidationScoreRequiredTitleRule("strict validation score needs a value"),
                        new StrictValidationScoreActiveGuardRule(9.5),
                        new StrictValidationScoreAllowedCountryRule(new ArrayList<>(List.of("tiered"))),
                        new StrictValidationScoreRequiredCodeRule("strict validation score needs this field"),
                        new StrictValidationScoreRequiredCountryRule("strict validation score needs this field"),
                        new StrictValidationScoreCodePrefixRule("OPS"))));
    }
}
