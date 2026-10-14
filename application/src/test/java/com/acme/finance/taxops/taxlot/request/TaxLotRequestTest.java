package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRequestTest {
    @Test
    void startsInRequested() {
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("code-666", "name-816");
        assertEquals(TaxLotRequestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("code-666", "name-816");
        try {
            item.moveTo(TaxLotRequestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotRequestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("code-666", "name-816");
        item.setStatus(TaxLotRequestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotRequestStatus.REQUESTED), "move");
    }
}
