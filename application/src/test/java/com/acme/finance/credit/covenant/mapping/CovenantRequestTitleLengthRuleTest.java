package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CovenantRequestTitleLengthRule rule = new CovenantRequestTitleLengthRule(32);
        CovenantRequest item = CovenantRequests.newCovenantRequest("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
