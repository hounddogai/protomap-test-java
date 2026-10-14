package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyAllocationBaselineRequiredNameRule rule = new LegacyAllocationBaselineRequiredNameRule("legacy allocation baseline needs a value");
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
