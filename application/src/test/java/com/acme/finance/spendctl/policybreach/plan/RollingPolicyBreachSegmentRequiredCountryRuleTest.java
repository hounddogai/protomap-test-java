package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSegmentRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        RollingPolicyBreachSegmentRequiredCountryRule rule = new RollingPolicyBreachSegmentRequiredCountryRule("rolling policy breach segment needs a value");
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
