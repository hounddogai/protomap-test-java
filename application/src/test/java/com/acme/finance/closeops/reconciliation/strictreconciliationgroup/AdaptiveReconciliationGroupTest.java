package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReconciliationGroupTest {
    @Test
    void startsInIdle() {
        AdaptiveReconciliationGroup item = AdaptiveReconciliationGroups.newAdaptiveReconciliationGroup("code-318", "label-982");
        assertEquals(AdaptiveReconciliationGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        AdaptiveReconciliationGroup item = AdaptiveReconciliationGroups.newAdaptiveReconciliationGroup("code-318", "label-982");
        try {
            item.moveTo(AdaptiveReconciliationGroupStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveReconciliationGroupStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptiveReconciliationGroup item = AdaptiveReconciliationGroups.newAdaptiveReconciliationGroup("code-318", "label-982");
        item.setStatus(AdaptiveReconciliationGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveReconciliationGroupStatus.IDLE), "move");
    }
}
