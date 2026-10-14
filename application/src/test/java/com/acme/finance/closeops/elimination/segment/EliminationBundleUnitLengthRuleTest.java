package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationBundleUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        EliminationBundleUnitLengthRule rule = new EliminationBundleUnitLengthRule(255);
        EliminationBundle item = EliminationBundles.newEliminationBundle("x", "y");
        item.setUnit("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
