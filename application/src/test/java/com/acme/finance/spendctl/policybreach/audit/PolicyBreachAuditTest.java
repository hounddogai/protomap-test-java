package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAuditTest {
    @Test
    void startsInNew() {
        PolicyBreachAudit item = PolicyBreachAudits.newPolicyBreachAudit("code-451", "title-844");
        assertEquals(PolicyBreachAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PolicyBreachAudit item = PolicyBreachAudits.newPolicyBreachAudit("code-451", "title-844");
        try {
            item.moveTo(PolicyBreachAuditStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachAuditStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PolicyBreachAudit item = PolicyBreachAudits.newPolicyBreachAudit("code-451", "title-844");
        item.setStatus(PolicyBreachAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachAuditStatus.NEW), "move");
    }
}
