package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantOverrideCodeLengthRule rule = new CovenantOverrideCodeLengthRule(3600);
        CovenantOverride item = CovenantOverrides.newCovenantOverride("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
