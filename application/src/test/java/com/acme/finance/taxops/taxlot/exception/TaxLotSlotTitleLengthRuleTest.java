package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxLotSlotTitleLengthRule rule = new TaxLotSlotTitleLengthRule(255);
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
