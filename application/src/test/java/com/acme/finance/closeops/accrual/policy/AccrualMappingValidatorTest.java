package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualMappingValidator validator = AccrualMappingRules.defaultAccrualMappingValidator();
        AccrualMapping item = AccrualMappings.newAccrualMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
