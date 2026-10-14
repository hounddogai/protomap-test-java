package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavClaimTest {
    @Test
    void startsInCreated() {
        NavClaim item = NavClaims.newNavClaim("code-895", "name-390");
        assertEquals(NavClaimStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        NavClaim item = NavClaims.newNavClaim("code-895", "name-390");
        try {
            item.moveTo(NavClaimStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavClaimStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        NavClaim item = NavClaims.newNavClaim("code-895", "name-390");
        item.setStatus(NavClaimStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavClaimStatus.CREATED), "move");
    }
}
