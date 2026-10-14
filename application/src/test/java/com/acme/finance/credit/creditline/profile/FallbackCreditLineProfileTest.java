package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCreditLineProfileTest {
    @Test
    void startsInProposed() {
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("code-725", "label-808");
        assertEquals(FallbackCreditLineProfileStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("code-725", "label-808");
        try {
            item.moveTo(FallbackCreditLineProfileStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCreditLineProfileStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("code-725", "label-808");
        item.setStatus(FallbackCreditLineProfileStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCreditLineProfileStatus.PROPOSED), "move");
    }
}
