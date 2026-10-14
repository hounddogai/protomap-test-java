package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAuditTest {
    @Test
    void startsInCreated() {
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("code-367", "title-382");
        assertEquals(PlanVersionAuditStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("code-367", "title-382");
        try {
            item.moveTo(PlanVersionAuditStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionAuditStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("code-367", "title-382");
        item.setStatus(PlanVersionAuditStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionAuditStatus.CREATED), "move");
    }
}
