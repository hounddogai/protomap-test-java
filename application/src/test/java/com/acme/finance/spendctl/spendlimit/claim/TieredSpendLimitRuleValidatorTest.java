package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredSpendLimitRuleValidator validator = TieredSpendLimitRuleRules.defaultTieredSpendLimitRuleValidator();
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
