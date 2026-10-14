package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLimitBreachGroupTest {
    @Test
    void startsInRequested() {
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("code-70", "title-208");
        assertEquals(ManualLimitBreachGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("code-70", "title-208");
        try {
            item.moveTo(ManualLimitBreachGroupStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLimitBreachGroupStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("code-70", "title-208");
        item.setStatus(ManualLimitBreachGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLimitBreachGroupStatus.REQUESTED), "move");
    }
}
