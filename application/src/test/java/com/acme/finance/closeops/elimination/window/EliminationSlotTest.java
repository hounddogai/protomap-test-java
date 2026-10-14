package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationSlotTest {
    @Test
    void startsInCreated() {
        EliminationSlot item = EliminationSlots.newEliminationSlot("code-843", "title-254");
        assertEquals(EliminationSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        EliminationSlot item = EliminationSlots.newEliminationSlot("code-843", "title-254");
        try {
            item.moveTo(EliminationSlotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationSlotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        EliminationSlot item = EliminationSlots.newEliminationSlot("code-843", "title-254");
        item.setStatus(EliminationSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationSlotStatus.CREATED), "move");
    }
}
