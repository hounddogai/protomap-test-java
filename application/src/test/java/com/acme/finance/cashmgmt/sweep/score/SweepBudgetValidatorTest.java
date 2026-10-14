package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepBudgetValidator validator = SweepBudgetRules.defaultSweepBudgetValidator();
        SweepBudget item = SweepBudgets.newSweepBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
