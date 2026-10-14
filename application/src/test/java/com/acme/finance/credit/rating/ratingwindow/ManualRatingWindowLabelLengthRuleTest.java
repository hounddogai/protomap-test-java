package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRatingWindowLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ManualRatingWindowLabelLengthRule rule = new ManualRatingWindowLabelLengthRule(16);
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
