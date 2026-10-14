package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RatingSlotRequiredNameRule rule = new RatingSlotRequiredNameRule("rating slot needs a value");
        RatingSlot item = RatingSlots.newRatingSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
