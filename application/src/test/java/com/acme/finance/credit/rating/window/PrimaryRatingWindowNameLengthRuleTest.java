package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryRatingWindowNameLengthRule rule = new PrimaryRatingWindowNameLengthRule(64);
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
