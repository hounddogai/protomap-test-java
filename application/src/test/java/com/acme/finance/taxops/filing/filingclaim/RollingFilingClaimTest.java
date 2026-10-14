package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingClaimTest {
    @Test
    void startsInNew() {
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("code-865", "label-1");
        assertEquals(RollingFilingClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("code-865", "label-1");
        try {
            item.moveTo(RollingFilingClaimStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFilingClaimStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("code-865", "label-1");
        item.setStatus(RollingFilingClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFilingClaimStatus.NEW), "move");
    }
}
