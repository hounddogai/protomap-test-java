package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachLedgerTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        LimitBreachLedgerTimezoneLengthRule rule = new LimitBreachLedgerTimezoneLengthRule(1000);
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("x", "y");
        item.setTimezone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
