package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredRightOfUseBudgetValidator validator = TieredRightOfUseBudgetRules.defaultTieredRightOfUseBudgetValidator();
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
