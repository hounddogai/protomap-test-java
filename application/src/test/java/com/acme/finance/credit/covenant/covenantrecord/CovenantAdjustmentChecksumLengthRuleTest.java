package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAdjustmentChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        CovenantAdjustmentChecksumLengthRule rule = new CovenantAdjustmentChecksumLengthRule(80);
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("x", "y");
        item.setChecksum("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
