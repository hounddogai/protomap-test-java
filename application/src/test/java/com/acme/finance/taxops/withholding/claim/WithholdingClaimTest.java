package com.acme.finance.taxops.withholding.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingClaimTest {
    @Test
    void startsInDraft() {
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("code-171", "title-48");
        assertEquals(WithholdingClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("code-171", "title-48");
        try {
            item.moveTo(WithholdingClaimStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingClaimStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("code-171", "title-48");
        item.setStatus(WithholdingClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingClaimStatus.DRAFT), "move");
    }
}
