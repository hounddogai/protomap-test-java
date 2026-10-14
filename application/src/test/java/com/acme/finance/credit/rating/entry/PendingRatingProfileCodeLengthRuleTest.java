package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRatingProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingRatingProfileCodeLengthRule rule = new PendingRatingProfileCodeLengthRule(32);
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
