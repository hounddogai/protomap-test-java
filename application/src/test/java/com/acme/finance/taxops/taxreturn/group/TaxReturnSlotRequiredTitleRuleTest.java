package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TaxReturnSlotRequiredTitleRule rule = new TaxReturnSlotRequiredTitleRule("tax return slot needs a value");
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
