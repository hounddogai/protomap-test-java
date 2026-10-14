package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingWindowCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        WithholdingWindowCurrencyLengthRule rule = new WithholdingWindowCurrencyLengthRule(3600);
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("x", "y");
        item.setCurrency("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
