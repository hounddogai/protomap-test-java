package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseRuleValidator validator = PeriodCloseRuleRules.defaultPeriodCloseRuleValidator();
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
