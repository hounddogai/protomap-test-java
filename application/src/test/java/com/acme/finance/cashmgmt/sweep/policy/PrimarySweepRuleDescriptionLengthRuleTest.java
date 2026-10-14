package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepRuleDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PrimarySweepRuleDescriptionLengthRule rule = new PrimarySweepRuleDescriptionLengthRule(64);
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
