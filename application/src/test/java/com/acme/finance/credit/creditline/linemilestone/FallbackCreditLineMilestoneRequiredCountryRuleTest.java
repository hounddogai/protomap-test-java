package com.acme.finance.credit.creditline.linemilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCreditLineMilestoneRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        FallbackCreditLineMilestoneRequiredCountryRule rule = new FallbackCreditLineMilestoneRequiredCountryRule("fallback credit line milestone needs this field");
        FallbackCreditLineMilestone item = FallbackCreditLineMilestones.newFallbackCreditLineMilestone("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
