package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SpendLimitRequestTitleLengthRule rule = new SpendLimitRequestTitleLengthRule(80);
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
