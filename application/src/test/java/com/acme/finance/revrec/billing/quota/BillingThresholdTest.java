package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingThresholdTest {
    @Test
    void startsInNew() {
        BillingThreshold item = BillingThresholds.newBillingThreshold("code-899", "name-285");
        assertEquals(BillingThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        BillingThreshold item = BillingThresholds.newBillingThreshold("code-899", "name-285");
        try {
            item.moveTo(BillingThresholdStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingThresholdStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BillingThreshold item = BillingThresholds.newBillingThreshold("code-899", "name-285");
        item.setStatus(BillingThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingThresholdStatus.NEW), "move");
    }
}
