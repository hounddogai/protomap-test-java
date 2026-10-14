package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCovenantTargetCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        LegacyCovenantTargetCountryLengthRule rule = new LegacyCovenantTargetCountryLengthRule(80);
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
