package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceTierTest {
    @Test
    void startsInNew() {
        PendingStandalonePriceTier item = PendingStandalonePriceTiers.newPendingStandalonePriceTier("code-709", "title-655");
        assertEquals(PendingStandalonePriceTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        PendingStandalonePriceTier item = PendingStandalonePriceTiers.newPendingStandalonePriceTier("code-709", "title-655");
        try {
            item.moveTo(PendingStandalonePriceTierStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingStandalonePriceTierStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingStandalonePriceTier item = PendingStandalonePriceTiers.newPendingStandalonePriceTier("code-709", "title-655");
        item.setStatus(PendingStandalonePriceTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingStandalonePriceTierStatus.NEW), "move");
    }
}
