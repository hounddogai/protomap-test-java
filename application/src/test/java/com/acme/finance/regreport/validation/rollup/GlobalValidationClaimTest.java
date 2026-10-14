package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalValidationClaimTest {
    @Test
    void startsInProposed() {
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("code-881", "label-307");
        assertEquals(GlobalValidationClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("code-881", "label-307");
        try {
            item.moveTo(GlobalValidationClaimStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalValidationClaimStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("code-881", "label-307");
        item.setStatus(GlobalValidationClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalValidationClaimStatus.PROPOSED), "move");
    }
}
