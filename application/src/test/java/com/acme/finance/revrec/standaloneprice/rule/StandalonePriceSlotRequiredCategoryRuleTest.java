package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSlotRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        StandalonePriceSlotRequiredCategoryRule rule = new StandalonePriceSlotRequiredCategoryRule("standalone price slot needs this field");
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
