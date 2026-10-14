package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCovenantAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledCovenantAuditCodeLengthRule rule = new ScheduledCovenantAuditCodeLengthRule(255);
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
