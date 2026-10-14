package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCreditLineProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackCreditLineProfileRequiredCodeRule rule = new FallbackCreditLineProfileRequiredCodeRule("fallback credit line profile needs this field");
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
