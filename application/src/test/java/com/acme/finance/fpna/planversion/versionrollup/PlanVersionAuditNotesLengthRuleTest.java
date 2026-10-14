package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAuditNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        PlanVersionAuditNotesLengthRule rule = new PlanVersionAuditNotesLengthRule(120);
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("x", "y");
        item.setNotes("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
