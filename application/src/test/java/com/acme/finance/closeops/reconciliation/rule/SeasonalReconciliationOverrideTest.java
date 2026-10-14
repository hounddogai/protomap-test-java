package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationOverrideTest {
    @Test
    void startsInIdle() {
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("code-515", "label-498");
        assertEquals(SeasonalReconciliationOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("code-515", "label-498");
        try {
            item.moveTo(SeasonalReconciliationOverrideStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalReconciliationOverrideStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("code-515", "label-498");
        item.setStatus(SeasonalReconciliationOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalReconciliationOverrideStatus.IDLE), "move");
    }
}
