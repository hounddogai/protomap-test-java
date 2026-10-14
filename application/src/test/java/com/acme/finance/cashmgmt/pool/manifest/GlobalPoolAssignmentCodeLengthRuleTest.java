package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPoolAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalPoolAssignmentCodeLengthRule rule = new GlobalPoolAssignmentCodeLengthRule(32);
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
