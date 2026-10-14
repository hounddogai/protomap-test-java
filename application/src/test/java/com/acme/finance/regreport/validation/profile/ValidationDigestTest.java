package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationDigestTest {
    @Test
    void startsInProposed() {
        ValidationDigest item = ValidationDigests.newValidationDigest("code-726", "name-319");
        assertEquals(ValidationDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ValidationDigest item = ValidationDigests.newValidationDigest("code-726", "name-319");
        try {
            item.moveTo(ValidationDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationDigest item = ValidationDigests.newValidationDigest("code-726", "name-319");
        item.setStatus(ValidationDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationDigestStatus.PROPOSED), "move");
    }
}
