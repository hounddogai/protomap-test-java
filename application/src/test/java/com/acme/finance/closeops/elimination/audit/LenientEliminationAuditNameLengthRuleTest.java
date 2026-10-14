package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientEliminationAuditNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientEliminationAuditNameLengthRule rule = new LenientEliminationAuditNameLengthRule(3600);
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
