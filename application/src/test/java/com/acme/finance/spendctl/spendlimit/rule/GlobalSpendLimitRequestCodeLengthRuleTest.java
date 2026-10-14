package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalSpendLimitRequestCodeLengthRule rule = new GlobalSpendLimitRequestCodeLengthRule(1000);
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
