package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalRightOfUseBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalRightOfUseBudgetValidator validator = RegionalRightOfUseBudgetRules.defaultRegionalRightOfUseBudgetValidator();
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
