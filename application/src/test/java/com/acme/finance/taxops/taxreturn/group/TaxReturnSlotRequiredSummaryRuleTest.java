package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnSlotRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        TaxReturnSlotRequiredSummaryRule rule = new TaxReturnSlotRequiredSummaryRule("tax return slot needs an entry");
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
