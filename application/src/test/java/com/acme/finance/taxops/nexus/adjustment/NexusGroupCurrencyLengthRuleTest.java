package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusGroupCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        NexusGroupCurrencyLengthRule rule = new NexusGroupCurrencyLengthRule(1000);
        NexusGroup item = NexusGroups.newNexusGroup("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
