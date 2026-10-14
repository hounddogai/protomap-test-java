package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingClaimTest {
    @Test
    void startsInDraft() {
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("code-879", "name-707");
        assertEquals(SeasonalFilingClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("code-879", "name-707");
        try {
            item.moveTo(SeasonalFilingClaimStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalFilingClaimStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("code-879", "name-707");
        item.setStatus(SeasonalFilingClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalFilingClaimStatus.DRAFT), "move");
    }
}
