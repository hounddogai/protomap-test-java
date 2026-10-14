package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceRequestTest {
    @Test
    void startsInIdle() {
        StandalonePriceRequest item = StandalonePriceRequests.newStandalonePriceRequest("code-197", "label-660");
        assertEquals(StandalonePriceRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StandalonePriceRequest item = StandalonePriceRequests.newStandalonePriceRequest("code-197", "label-660");
        try {
            item.moveTo(StandalonePriceRequestStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceRequestStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StandalonePriceRequest item = StandalonePriceRequests.newStandalonePriceRequest("code-197", "label-660");
        item.setStatus(StandalonePriceRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceRequestStatus.IDLE), "move");
    }
}
