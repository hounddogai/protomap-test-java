package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimarySweepRuleCodeLengthRule rule = new PrimarySweepRuleCodeLengthRule(3600);
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
