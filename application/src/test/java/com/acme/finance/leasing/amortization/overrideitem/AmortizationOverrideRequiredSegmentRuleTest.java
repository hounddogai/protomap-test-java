package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationOverrideRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        AmortizationOverrideRequiredSegmentRule rule = new AmortizationOverrideRequiredSegmentRule("amortization override needs an entry");
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
