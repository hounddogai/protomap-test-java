package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRatingProfileRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingRatingProfileRequiredNameRule rule = new PendingRatingProfileRequiredNameRule("pending rating profile needs an entry");
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
