package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationOverrideRequiredCodeRule rule = new AmortizationOverrideRequiredCodeRule("amortization override needs a value");
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
