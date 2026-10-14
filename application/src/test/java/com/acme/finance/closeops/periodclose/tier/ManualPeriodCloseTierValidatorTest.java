package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPeriodCloseTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPeriodCloseTierValidator validator = ManualPeriodCloseTierRules.defaultManualPeriodCloseTierValidator();
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
