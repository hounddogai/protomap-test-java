package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ConsolidationAdjustmentCodeLengthRule rule = new ConsolidationAdjustmentCodeLengthRule(1000);
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
