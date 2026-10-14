package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyScenarioRequestTest {
    @Test
    void startsInNew() {
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("code-336", "title-929");
        assertEquals(LegacyScenarioRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("code-336", "title-929");
        try {
            item.moveTo(LegacyScenarioRequestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyScenarioRequestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("code-336", "title-929");
        item.setStatus(LegacyScenarioRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyScenarioRequestStatus.NEW), "move");
    }
}
