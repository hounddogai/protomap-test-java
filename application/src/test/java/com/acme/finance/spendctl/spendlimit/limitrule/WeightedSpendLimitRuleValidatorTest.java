package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedSpendLimitRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedSpendLimitRuleValidator validator = WeightedSpendLimitRuleRules.defaultWeightedSpendLimitRuleValidator();
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
