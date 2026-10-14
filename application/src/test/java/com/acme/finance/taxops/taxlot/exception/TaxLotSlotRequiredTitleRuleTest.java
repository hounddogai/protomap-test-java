package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TaxLotSlotRequiredTitleRule rule = new TaxLotSlotRequiredTitleRule("tax lot slot needs this field");
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
