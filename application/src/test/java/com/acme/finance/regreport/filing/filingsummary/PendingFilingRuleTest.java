package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingRuleTest {
    @Test
    void startsInPlanned() {
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("code-85", "title-197");
        assertEquals(PendingFilingRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("code-85", "title-197");
        try {
            item.moveTo(PendingFilingRuleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingFilingRuleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("code-85", "title-197");
        item.setStatus(PendingFilingRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingFilingRuleStatus.PLANNED), "move");
    }
}
