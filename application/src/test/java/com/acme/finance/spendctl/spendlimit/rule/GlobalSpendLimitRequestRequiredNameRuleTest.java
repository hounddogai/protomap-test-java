package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalSpendLimitRequestRequiredNameRule rule = new GlobalSpendLimitRequestRequiredNameRule("global spend limit request needs a value");
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
