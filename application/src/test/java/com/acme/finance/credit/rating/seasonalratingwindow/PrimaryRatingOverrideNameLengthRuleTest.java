package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryRatingOverrideNameLengthRule rule = new PrimaryRatingOverrideNameLengthRule(1000);
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
