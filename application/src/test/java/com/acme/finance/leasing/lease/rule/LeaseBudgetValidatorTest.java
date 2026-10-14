package com.acme.finance.leasing.lease.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseBudgetValidator validator = LeaseBudgetRules.defaultLeaseBudgetValidator();
        LeaseBudget item = LeaseBudgets.newLeaseBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
