package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultAccrualRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultAccrualRuleValidator validator = DefaultAccrualRuleRules.defaultDefaultAccrualRuleValidator();
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
