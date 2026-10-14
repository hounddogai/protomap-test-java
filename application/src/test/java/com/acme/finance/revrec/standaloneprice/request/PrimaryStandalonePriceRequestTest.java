package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceRequestTest {
    @Test
    void startsInPlanned() {
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("code-35", "title-928");
        assertEquals(PrimaryStandalonePriceRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("code-35", "title-928");
        try {
            item.moveTo(PrimaryStandalonePriceRequestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryStandalonePriceRequestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("code-35", "title-928");
        item.setStatus(PrimaryStandalonePriceRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryStandalonePriceRequestStatus.PLANNED), "move");
    }
}
