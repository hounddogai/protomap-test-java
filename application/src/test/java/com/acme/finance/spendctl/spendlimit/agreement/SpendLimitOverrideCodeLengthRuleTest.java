package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitOverrideCodeLengthRule rule = new SpendLimitOverrideCodeLengthRule(120);
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
