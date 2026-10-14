package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationClaimTest {
    @Test
    void startsInDraft() {
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("code-357", "title-684");
        assertEquals(ConsolidationClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("code-357", "title-684");
        try {
            item.moveTo(ConsolidationClaimStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationClaimStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("code-357", "title-684");
        item.setStatus(ConsolidationClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationClaimStatus.DRAFT), "move");
    }
}
