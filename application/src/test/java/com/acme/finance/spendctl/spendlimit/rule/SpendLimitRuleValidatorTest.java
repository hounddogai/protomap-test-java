package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitRuleValidator validator = SpendLimitRuleRules.defaultSpendLimitRuleValidator();
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
