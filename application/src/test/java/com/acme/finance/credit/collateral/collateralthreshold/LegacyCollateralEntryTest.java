package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCollateralEntryTest {
    @Test
    void startsInPlanned() {
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("code-155", "label-519");
        assertEquals(LegacyCollateralEntryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("code-155", "label-519");
        try {
            item.moveTo(LegacyCollateralEntryStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCollateralEntryStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("code-155", "label-519");
        item.setStatus(LegacyCollateralEntryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCollateralEntryStatus.PLANNED), "move");
    }
}
