package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        FallbackDeferralOverrideRequiredOwnerIdRule rule = new FallbackDeferralOverrideRequiredOwnerIdRule("fallback deferral override needs this field");
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
