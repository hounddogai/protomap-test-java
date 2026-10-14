package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationThresholdPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        EliminationThresholdPhoneLengthRule rule = new EliminationThresholdPhoneLengthRule(80);
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("x", "y");
        item.setPhone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
