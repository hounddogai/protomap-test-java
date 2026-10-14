package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SpendLimitScoreRequiredNameRule rule = new SpendLimitScoreRequiredNameRule("spend limit score needs a value");
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
