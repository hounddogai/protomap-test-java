package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNexusRequestTest {
    @Test
    void startsInProposed() {
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("code-557", "title-478");
        assertEquals(RollingNexusRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("code-557", "title-478");
        try {
            item.moveTo(RollingNexusRequestStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingNexusRequestStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("code-557", "title-478");
        item.setStatus(RollingNexusRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingNexusRequestStatus.PROPOSED), "move");
    }
}
