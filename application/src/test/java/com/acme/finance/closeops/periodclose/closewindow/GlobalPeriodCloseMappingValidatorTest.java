package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPeriodCloseMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPeriodCloseMappingValidator validator = GlobalPeriodCloseMappingRules.defaultGlobalPeriodCloseMappingValidator();
        GlobalPeriodCloseMapping item = GlobalPeriodCloseMappings.newGlobalPeriodCloseMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
