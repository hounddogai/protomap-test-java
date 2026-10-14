package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAuditRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        PlanVersionAuditRequiredNotesRule rule = new PlanVersionAuditRequiredNotesRule("plan version audit needs a value");
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
