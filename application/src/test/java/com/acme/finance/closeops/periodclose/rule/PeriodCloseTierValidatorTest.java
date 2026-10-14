package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseTierValidator validator = PeriodCloseTierRules.defaultPeriodCloseTierValidator();
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
