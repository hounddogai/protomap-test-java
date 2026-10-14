package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusAdjustmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        GlobalNexusAdjustmentNameLengthRule rule = new GlobalNexusAdjustmentNameLengthRule(32);
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
