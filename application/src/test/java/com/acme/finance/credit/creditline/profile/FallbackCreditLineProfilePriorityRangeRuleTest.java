package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCreditLineProfilePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        FallbackCreditLineProfilePriorityRangeRule rule = new FallbackCreditLineProfilePriorityRangeRule(16, 1000);
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
