package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCovenantAuditLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryCovenantAuditLabelLengthRule rule = new PrimaryCovenantAuditLabelLengthRule(32);
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
