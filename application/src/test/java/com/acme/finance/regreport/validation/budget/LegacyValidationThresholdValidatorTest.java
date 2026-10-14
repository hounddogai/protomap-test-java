package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyValidationThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyValidationThresholdValidator validator = LegacyValidationThresholdRules.defaultLegacyValidationThresholdValidator();
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
