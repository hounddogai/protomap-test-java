package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantAuditCodeLengthRule rule = new CovenantAuditCodeLengthRule(255);
        CovenantAudit item = CovenantAudits.newCovenantAudit("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
