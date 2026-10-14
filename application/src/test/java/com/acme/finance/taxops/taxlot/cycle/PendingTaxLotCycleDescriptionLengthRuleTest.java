package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotCycleDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PendingTaxLotCycleDescriptionLengthRule rule = new PendingTaxLotCycleDescriptionLengthRule(255);
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("x", "y");
        item.setDescription("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
