package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantRequestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CovenantRequestLabelLengthRule rule = new CovenantRequestLabelLengthRule(120);
        CovenantRequest item = CovenantRequests.newCovenantRequest("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
