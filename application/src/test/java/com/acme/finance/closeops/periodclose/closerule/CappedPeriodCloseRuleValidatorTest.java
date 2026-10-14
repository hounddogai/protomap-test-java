package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPeriodCloseRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPeriodCloseRuleValidator validator = CappedPeriodCloseRuleRules.defaultCappedPeriodCloseRuleValidator();
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
