package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRequestRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        SpendLimitRequestRequiredPhoneRule rule = new SpendLimitRequestRequiredPhoneRule("spend limit request needs this field");
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
