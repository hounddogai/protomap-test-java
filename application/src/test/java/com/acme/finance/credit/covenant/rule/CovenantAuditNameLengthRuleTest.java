package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAuditNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CovenantAuditNameLengthRule rule = new CovenantAuditNameLengthRule(3600);
        CovenantAudit item = CovenantAudits.newCovenantAudit("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
