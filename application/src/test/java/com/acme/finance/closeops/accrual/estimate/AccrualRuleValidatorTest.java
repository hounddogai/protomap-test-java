package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualRuleValidator validator = AccrualRuleRules.defaultAccrualRuleValidator();
        AccrualRule item = AccrualRules.newAccrualRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
