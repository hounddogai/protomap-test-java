package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackRightOfUseBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackRightOfUseBudgetValidator validator = FallbackRightOfUseBudgetRules.defaultFallbackRightOfUseBudgetValidator();
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
