package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBillingThresholdTest {
    @Test
    void startsInRequested() {
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("code-861", "title-472");
        assertEquals(ScheduledBillingThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("code-861", "title-472");
        try {
            item.moveTo(ScheduledBillingThresholdStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledBillingThresholdStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("code-861", "title-472");
        item.setStatus(ScheduledBillingThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledBillingThresholdStatus.REQUESTED), "move");
    }
}
