package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryRatingOverrideRequiredCodeRule rule = new PrimaryRatingOverrideRequiredCodeRule("primary rating override needs an entry");
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
