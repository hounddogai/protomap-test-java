package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingSlotRequiredCodeRule rule = new RatingSlotRequiredCodeRule("rating slot needs an entry");
        RatingSlot item = RatingSlots.newRatingSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
