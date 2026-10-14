package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalLimitBreachSnapshotTest {
    @Test
    void startsInDraft() {
        RegionalLimitBreachSnapshot item = RegionalLimitBreachSnapshots.newRegionalLimitBreachSnapshot("code-413", "label-468");
        assertEquals(RegionalLimitBreachSnapshotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RegionalLimitBreachSnapshot item = RegionalLimitBreachSnapshots.newRegionalLimitBreachSnapshot("code-413", "label-468");
        try {
            item.moveTo(RegionalLimitBreachSnapshotStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalLimitBreachSnapshotStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalLimitBreachSnapshot item = RegionalLimitBreachSnapshots.newRegionalLimitBreachSnapshot("code-413", "label-468");
        item.setStatus(RegionalLimitBreachSnapshotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalLimitBreachSnapshotStatus.DRAFT), "move");
    }
}
