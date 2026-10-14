package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotSlotCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        TaxLotSlotCostRangeRule rule = new TaxLotSlotCostRangeRule(8.1, 2465.8);
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("x", "y");
        item.setCost(2467.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
