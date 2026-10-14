package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyAllocationBaselineRequiredCodeRule rule = new LegacyAllocationBaselineRequiredCodeRule("legacy allocation baseline needs an entry");
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
