package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DeferralMappingLabelLengthRule rule = new DeferralMappingLabelLengthRule(16);
        DeferralMapping item = DeferralMappings.newDeferralMapping("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
