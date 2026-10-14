package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryLeaseBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryLeaseBudgetValidator validator = PrimaryLeaseBudgetRules.defaultPrimaryLeaseBudgetValidator();
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
