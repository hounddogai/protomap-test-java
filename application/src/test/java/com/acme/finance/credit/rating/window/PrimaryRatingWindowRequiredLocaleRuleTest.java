package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingWindowRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        PrimaryRatingWindowRequiredLocaleRule rule = new PrimaryRatingWindowRequiredLocaleRule("primary rating window needs this field");
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
