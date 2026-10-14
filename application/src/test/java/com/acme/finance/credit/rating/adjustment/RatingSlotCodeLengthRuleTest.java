package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingSlotCodeLengthRule rule = new RatingSlotCodeLengthRule(16);
        RatingSlot item = RatingSlots.newRatingSlot("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
