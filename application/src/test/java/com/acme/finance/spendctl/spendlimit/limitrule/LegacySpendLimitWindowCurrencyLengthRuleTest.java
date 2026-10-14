package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        LegacySpendLimitWindowCurrencyLengthRule rule = new LegacySpendLimitWindowCurrencyLengthRule(16);
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("x", "y");
        item.setCurrency("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
