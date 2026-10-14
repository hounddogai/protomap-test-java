package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SweepRuleRequiredNameRule rule = new SweepRuleRequiredNameRule("sweep rule needs a value");
        SweepRule item = SweepRules.newSweepRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
