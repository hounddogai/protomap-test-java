package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDeferralClaimTest {
    @Test
    void startsInProposed() {
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("code-412", "name-396");
        assertEquals(ManualDeferralClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("code-412", "name-396");
        try {
            item.moveTo(ManualDeferralClaimStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualDeferralClaimStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("code-412", "name-396");
        item.setStatus(ManualDeferralClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualDeferralClaimStatus.PROPOSED), "move");
    }
}
