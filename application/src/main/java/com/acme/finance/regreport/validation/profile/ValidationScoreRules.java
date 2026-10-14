package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public final class ValidationScoreRules {
    private ValidationScoreRules() {}

    public static ValidationScoreValidator defaultValidationScoreValidator() {
        return new ValidationScoreValidator(
                new ArrayList<>(List.of(
                        new ValidationScoreLabelLengthRule(255),
                        new ValidationScoreCodeLengthRule(32),
                        new ValidationScorePinnedGuardRule(0.2),
                        new ValidationScoreThresholdRangeRule(4.4, 4745.7),
                        new ValidationScoreMinimumRangeRule(6.5, 1758.0))));
    }
}
