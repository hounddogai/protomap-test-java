package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptRequestTest {
    @Test
    void startsInCreated() {
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("code-424", "name-407");
        assertEquals(AdaptiveReceiptRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("code-424", "name-407");
        try {
            item.moveTo(AdaptiveReceiptRequestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveReceiptRequestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("code-424", "name-407");
        item.setStatus(AdaptiveReceiptRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveReceiptRequestStatus.CREATED), "move");
    }
}
