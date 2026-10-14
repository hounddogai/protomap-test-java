package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCollateralRequestTest {
    @Test
    void startsInOpen() {
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("code-353", "name-271");
        assertEquals(LegacyCollateralRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("code-353", "name-271");
        try {
            item.moveTo(LegacyCollateralRequestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCollateralRequestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("code-353", "name-271");
        item.setStatus(LegacyCollateralRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCollateralRequestStatus.OPEN), "move");
    }
}
