package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitScoreRequiredCodeRule rule = new SpendLimitScoreRequiredCodeRule("spend limit score needs an entry");
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
