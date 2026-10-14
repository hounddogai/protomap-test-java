package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        GlobalSpendLimitRequestRequiredChannelRule rule = new GlobalSpendLimitRequestRequiredChannelRule("global spend limit request needs this field");
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
