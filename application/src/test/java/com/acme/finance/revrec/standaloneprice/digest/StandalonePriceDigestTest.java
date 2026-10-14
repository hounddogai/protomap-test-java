package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceDigestTest {
    @Test
    void startsInDraft() {
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("code-929", "name-276");
        assertEquals(StandalonePriceDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("code-929", "name-276");
        try {
            item.moveTo(StandalonePriceDigestStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceDigestStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("code-929", "name-276");
        item.setStatus(StandalonePriceDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceDigestStatus.DRAFT), "move");
    }
}
