package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantBaselineCodeLengthRule rule = new CovenantBaselineCodeLengthRule(86400);
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
