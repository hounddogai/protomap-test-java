package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCreditLineProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackCreditLineProfileRequiredLabelRule rule = new FallbackCreditLineProfileRequiredLabelRule("fallback credit line profile needs an entry");
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
