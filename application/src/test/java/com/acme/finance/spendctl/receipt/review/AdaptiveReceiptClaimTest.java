package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptClaimTest {
    @Test
    void startsInNew() {
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("code-261", "label-299");
        assertEquals(AdaptiveReceiptClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("code-261", "label-299");
        try {
            item.moveTo(AdaptiveReceiptClaimStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveReceiptClaimStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("code-261", "label-299");
        item.setStatus(AdaptiveReceiptClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveReceiptClaimStatus.NEW), "move");
    }
}
