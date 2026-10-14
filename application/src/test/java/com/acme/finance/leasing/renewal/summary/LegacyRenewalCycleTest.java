package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRenewalCycleTest {
    @Test
    void startsInDraft() {
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("code-496", "label-836");
        assertEquals(LegacyRenewalCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("code-496", "label-836");
        try {
            item.moveTo(LegacyRenewalCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyRenewalCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("code-496", "label-836");
        item.setStatus(LegacyRenewalCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyRenewalCycleStatus.DRAFT), "move");
    }
}
