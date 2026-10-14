package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusBaselineDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        NexusBaselineDiscountRangeRule rule = new NexusBaselineDiscountRangeRule(6.8, 4063.9);
        NexusBaseline item = NexusBaselines.newNexusBaseline("x", "y");
        item.setDiscount(4065.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
