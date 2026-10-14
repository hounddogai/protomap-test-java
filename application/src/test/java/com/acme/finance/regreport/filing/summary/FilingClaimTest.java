package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingClaimTest {
    @Test
    void startsInProposed() {
        FilingClaim item = FilingClaims.newFilingClaim("code-984", "title-922");
        assertEquals(FilingClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        FilingClaim item = FilingClaims.newFilingClaim("code-984", "title-922");
        try {
            item.moveTo(FilingClaimStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingClaimStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingClaim item = FilingClaims.newFilingClaim("code-984", "title-922");
        item.setStatus(FilingClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingClaimStatus.PROPOSED), "move");
    }
}
