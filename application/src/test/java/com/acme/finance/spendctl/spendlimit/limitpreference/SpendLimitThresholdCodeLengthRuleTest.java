package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitThresholdCodeLengthRule rule = new SpendLimitThresholdCodeLengthRule(120);
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
