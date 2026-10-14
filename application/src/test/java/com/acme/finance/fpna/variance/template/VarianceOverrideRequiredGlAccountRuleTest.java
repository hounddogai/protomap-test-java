package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceOverrideRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        VarianceOverrideRequiredGlAccountRule rule = new VarianceOverrideRequiredGlAccountRule("variance override needs this field");
        VarianceOverride item = VarianceOverrides.newVarianceOverride("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
