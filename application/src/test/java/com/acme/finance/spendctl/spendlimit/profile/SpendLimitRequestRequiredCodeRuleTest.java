package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitRequestRequiredCodeRule rule = new SpendLimitRequestRequiredCodeRule("spend limit request needs this field");
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
