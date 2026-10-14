package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseClaimTest {
    @Test
    void startsInOpen() {
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("code-972", "title-881");
        assertEquals(RightOfUseClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("code-972", "title-881");
        try {
            item.moveTo(RightOfUseClaimStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseClaimStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("code-972", "title-881");
        item.setStatus(RightOfUseClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseClaimStatus.OPEN), "move");
    }
}
