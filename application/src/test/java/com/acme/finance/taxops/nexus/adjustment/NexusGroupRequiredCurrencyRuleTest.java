package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusGroupRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        NexusGroupRequiredCurrencyRule rule = new NexusGroupRequiredCurrencyRule("nexus group needs a value");
        NexusGroup item = NexusGroups.newNexusGroup("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
