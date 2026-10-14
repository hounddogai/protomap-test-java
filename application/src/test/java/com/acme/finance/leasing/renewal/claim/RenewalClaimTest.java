package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalClaimTest {
    @Test
    void startsInNew() {
        RenewalClaim item = RenewalClaims.newRenewalClaim("code-73", "label-643");
        assertEquals(RenewalClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        RenewalClaim item = RenewalClaims.newRenewalClaim("code-73", "label-643");
        try {
            item.moveTo(RenewalClaimStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalClaimStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RenewalClaim item = RenewalClaims.newRenewalClaim("code-73", "label-643");
        item.setStatus(RenewalClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalClaimStatus.NEW), "move");
    }
}
