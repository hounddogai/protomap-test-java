package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionProfilePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        CashPositionProfilePhoneLengthRule rule = new CashPositionProfilePhoneLengthRule(255);
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
