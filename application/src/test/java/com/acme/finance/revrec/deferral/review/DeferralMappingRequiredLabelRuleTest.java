package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DeferralMappingRequiredLabelRule rule = new DeferralMappingRequiredLabelRule("deferral mapping needs this field");
        DeferralMapping item = DeferralMappings.newDeferralMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
