package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingWindowRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PrimaryRatingWindowRequiredEntityCodeRule rule = new PrimaryRatingWindowRequiredEntityCodeRule("primary rating window needs an entry");
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
