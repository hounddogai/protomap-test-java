package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSlotDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        StandalonePriceSlotDescriptionLengthRule rule = new StandalonePriceSlotDescriptionLengthRule(80);
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("x", "y");
        item.setDescription("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
