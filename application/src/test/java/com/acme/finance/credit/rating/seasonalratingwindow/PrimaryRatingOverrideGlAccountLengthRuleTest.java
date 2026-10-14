package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        PrimaryRatingOverrideGlAccountLengthRule rule = new PrimaryRatingOverrideGlAccountLengthRule(80);
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
