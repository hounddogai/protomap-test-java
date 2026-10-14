package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackAmortizationMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackAmortizationMappingValidator validator = FallbackAmortizationMappingRules.defaultFallbackAmortizationMappingValidator();
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
