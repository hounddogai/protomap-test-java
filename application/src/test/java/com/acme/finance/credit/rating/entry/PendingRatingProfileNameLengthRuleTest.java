package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRatingProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingRatingProfileNameLengthRule rule = new PendingRatingProfileNameLengthRule(3600);
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
