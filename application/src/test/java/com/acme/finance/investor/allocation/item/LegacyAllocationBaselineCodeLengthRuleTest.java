package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyAllocationBaselineCodeLengthRule rule = new LegacyAllocationBaselineCodeLengthRule(80);
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
