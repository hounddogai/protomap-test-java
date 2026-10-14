package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRequestPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        SpendLimitRequestPhoneLengthRule rule = new SpendLimitRequestPhoneLengthRule(255);
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
