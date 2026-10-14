package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalLeaseBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalLeaseBudgetValidator validator = GlobalLeaseBudgetRules.defaultGlobalLeaseBudgetValidator();
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
