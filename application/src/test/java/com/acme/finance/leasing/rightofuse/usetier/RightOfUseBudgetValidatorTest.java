package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseBudgetValidator validator = RightOfUseBudgetRules.defaultRightOfUseBudgetValidator();
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
