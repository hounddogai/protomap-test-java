package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNexusRequestTest {
    @Test
    void startsInProposed() {
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("code-71", "title-417");
        assertEquals(SeasonalNexusRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("code-71", "title-417");
        try {
            item.moveTo(SeasonalNexusRequestStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalNexusRequestStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("code-71", "title-417");
        item.setStatus(SeasonalNexusRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalNexusRequestStatus.PROPOSED), "move");
    }
}
