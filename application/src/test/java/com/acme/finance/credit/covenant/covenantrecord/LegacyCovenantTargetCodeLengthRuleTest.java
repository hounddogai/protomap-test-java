package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCovenantTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyCovenantTargetCodeLengthRule rule = new LegacyCovenantTargetCodeLengthRule(80);
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
