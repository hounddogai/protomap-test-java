package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCapitalCallOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingCapitalCallOverrideNameLengthRule rule = new PendingCapitalCallOverrideNameLengthRule(80);
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
