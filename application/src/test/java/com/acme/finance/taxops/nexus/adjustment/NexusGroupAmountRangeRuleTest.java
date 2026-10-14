package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusGroupAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        NexusGroupAmountRangeRule rule = new NexusGroupAmountRangeRule(4.5, 1021.2);
        NexusGroup item = NexusGroups.newNexusGroup("x", "y");
        item.setAmount(1022.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
