package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingSlotRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        WithholdingSlotRequiredCountryRule rule = new WithholdingSlotRequiredCountryRule("withholding slot needs an entry");
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
