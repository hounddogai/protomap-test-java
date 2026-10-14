package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedTaxReturnSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedTaxReturnSlotRequiredNameRule rule = new CappedTaxReturnSlotRequiredNameRule("capped tax return slot needs this field");
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
