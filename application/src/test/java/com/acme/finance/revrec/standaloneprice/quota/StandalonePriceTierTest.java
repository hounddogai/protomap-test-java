package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTierTest {
    @Test
    void startsInDraft() {
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("code-787", "name-42");
        assertEquals(StandalonePriceTierStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("code-787", "name-42");
        try {
            item.moveTo(StandalonePriceTierStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceTierStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("code-787", "name-42");
        item.setStatus(StandalonePriceTierStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceTierStatus.DRAFT), "move");
    }
}
