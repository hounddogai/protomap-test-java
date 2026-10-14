package com.acme.finance.credit.rating.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRatingOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedRatingOverrideLabelLengthRule rule = new CappedRatingOverrideLabelLengthRule(120);
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
