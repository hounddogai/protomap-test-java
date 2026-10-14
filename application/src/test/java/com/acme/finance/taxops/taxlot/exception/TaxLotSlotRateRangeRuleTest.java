package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotSlotRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        TaxLotSlotRateRangeRule rule = new TaxLotSlotRateRangeRule(9.7, 4001.2);
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("x", "y");
        item.setRate(4002.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
