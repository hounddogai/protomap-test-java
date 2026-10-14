package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationClaimTest {
    @Test
    void startsInProposed() {
        ValidationClaim item = ValidationClaims.newValidationClaim("code-743", "label-221");
        assertEquals(ValidationClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ValidationClaim item = ValidationClaims.newValidationClaim("code-743", "label-221");
        try {
            item.moveTo(ValidationClaimStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationClaimStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationClaim item = ValidationClaims.newValidationClaim("code-743", "label-221");
        item.setStatus(ValidationClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationClaimStatus.PROPOSED), "move");
    }
}
