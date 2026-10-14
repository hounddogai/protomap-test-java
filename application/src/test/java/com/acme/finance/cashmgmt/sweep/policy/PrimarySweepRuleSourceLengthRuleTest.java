package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepRuleSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        PrimarySweepRuleSourceLengthRule rule = new PrimarySweepRuleSourceLengthRule(64);
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("x", "y");
        item.setSource("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
