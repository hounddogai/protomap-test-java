package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepRuleRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        PrimarySweepRuleRequiredSourceRule rule = new PrimarySweepRuleRequiredSourceRule("primary sweep rule needs this field");
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
