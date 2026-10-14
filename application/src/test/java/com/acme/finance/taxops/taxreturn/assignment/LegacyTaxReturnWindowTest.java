package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnWindowTest {
    @Test
    void startsInPlanned() {
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("code-674", "name-476");
        assertEquals(LegacyTaxReturnWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("code-674", "name-476");
        try {
            item.moveTo(LegacyTaxReturnWindowStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyTaxReturnWindowStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("code-674", "name-476");
        item.setStatus(LegacyTaxReturnWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyTaxReturnWindowStatus.PLANNED), "move");
    }
}
