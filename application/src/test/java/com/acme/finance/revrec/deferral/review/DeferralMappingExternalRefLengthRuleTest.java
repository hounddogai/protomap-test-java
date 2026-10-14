package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralMappingExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        DeferralMappingExternalRefLengthRule rule = new DeferralMappingExternalRefLengthRule(16);
        DeferralMapping item = DeferralMappings.newDeferralMapping("x", "y");
        item.setExternalRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
