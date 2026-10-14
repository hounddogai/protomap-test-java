package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitScoreCodeLengthRule rule = new SpendLimitScoreCodeLengthRule(64);
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
