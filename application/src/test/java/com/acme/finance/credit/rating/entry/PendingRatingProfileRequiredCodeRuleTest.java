package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRatingProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingRatingProfileRequiredCodeRule rule = new PendingRatingProfileRequiredCodeRule("pending rating profile needs a value");
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
