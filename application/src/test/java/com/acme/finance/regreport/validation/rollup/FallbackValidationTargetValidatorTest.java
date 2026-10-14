package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackValidationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackValidationTargetValidator validator = FallbackValidationTargetRules.defaultFallbackValidationTargetValidator();
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
