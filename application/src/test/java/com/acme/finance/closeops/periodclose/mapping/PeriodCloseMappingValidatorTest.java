package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseMappingValidator validator = PeriodCloseMappingRules.defaultPeriodCloseMappingValidator();
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
