package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SweepRuleRequiredCodeRule rule = new SweepRuleRequiredCodeRule("sweep rule needs this field");
        SweepRule item = SweepRules.newSweepRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
