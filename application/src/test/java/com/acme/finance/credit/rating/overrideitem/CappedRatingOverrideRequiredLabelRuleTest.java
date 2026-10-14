package com.acme.finance.credit.rating.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRatingOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedRatingOverrideRequiredLabelRule rule = new CappedRatingOverrideRequiredLabelRule("capped rating override needs this field");
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
