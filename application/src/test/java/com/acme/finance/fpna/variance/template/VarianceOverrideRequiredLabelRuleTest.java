package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VarianceOverrideRequiredLabelRule rule = new VarianceOverrideRequiredLabelRule("variance override needs a value");
        VarianceOverride item = VarianceOverrides.newVarianceOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
