package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRatingWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualRatingWindowCodeLengthRule rule = new ManualRatingWindowCodeLengthRule(255);
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
