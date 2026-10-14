package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceClaimTest {
    @Test
    void startsInOpen() {
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("code-628", "name-724");
        assertEquals(CappedStandalonePriceClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("code-628", "name-724");
        try {
            item.moveTo(CappedStandalonePriceClaimStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedStandalonePriceClaimStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("code-628", "name-724");
        item.setStatus(CappedStandalonePriceClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedStandalonePriceClaimStatus.OPEN), "move");
    }
}
