package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRatingProfileSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        PendingRatingProfileSourceLengthRule rule = new PendingRatingProfileSourceLengthRule(120);
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
