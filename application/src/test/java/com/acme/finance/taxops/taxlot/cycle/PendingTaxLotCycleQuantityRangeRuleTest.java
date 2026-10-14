package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotCycleQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PendingTaxLotCycleQuantityRangeRule rule = new PendingTaxLotCycleQuantityRangeRule(64, 80);
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
