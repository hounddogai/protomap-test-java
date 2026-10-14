package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLimitBreachAuditTest {
    @Test
    void startsInRequested() {
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("code-278", "name-725");
        assertEquals(GlobalLimitBreachAuditStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("code-278", "name-725");
        try {
            item.moveTo(GlobalLimitBreachAuditStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalLimitBreachAuditStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("code-278", "name-725");
        item.setStatus(GlobalLimitBreachAuditStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalLimitBreachAuditStatus.REQUESTED), "move");
    }
}
