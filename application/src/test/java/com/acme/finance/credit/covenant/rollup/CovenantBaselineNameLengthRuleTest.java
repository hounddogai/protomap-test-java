package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CovenantBaselineNameLengthRule rule = new CovenantBaselineNameLengthRule(32);
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
