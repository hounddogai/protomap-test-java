package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPoolAssignmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        GlobalPoolAssignmentCurrencyLengthRule rule = new GlobalPoolAssignmentCurrencyLengthRule(255);
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("x", "y");
        item.setCurrency("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
