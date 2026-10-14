package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationClaimTest {
    @Test
    void startsInRequested() {
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("code-958", "name-377");
        assertEquals(ScheduledValidationClaimStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("code-958", "name-377");
        try {
            item.moveTo(ScheduledValidationClaimStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledValidationClaimStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("code-958", "name-377");
        item.setStatus(ScheduledValidationClaimStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledValidationClaimStatus.REQUESTED), "move");
    }
}
