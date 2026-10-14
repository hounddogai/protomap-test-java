package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;

public final class ValidationCheckpointRules {
    private ValidationCheckpointRules() {}

    public static ValidationCheckpointValidator defaultValidationCheckpointValidator() {
        return new ValidationCheckpointValidator(
                new ArrayList<>(List.of(
                        new ValidationCheckpointRequiredCodeRule("validation checkpoint needs an entry"),
                        new ValidationCheckpointBudgetRangeRule(5.2, 2228.4),
                        new ValidationCheckpointRatioRangeRule(9.4, 3250.5),
                        new ValidationCheckpointAllowedCodeRule(new ArrayList<>()),
                        new ValidationCheckpointRequiredLabelRule("validation checkpoint needs this field"),
                        new ValidationCheckpointCodePrefixRule("ACM"))));
    }
}
