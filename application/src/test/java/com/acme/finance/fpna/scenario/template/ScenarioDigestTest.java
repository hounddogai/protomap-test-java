package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioDigestTest {
    @Test
    void startsInCreated() {
        ScenarioDigest item = ScenarioDigests.newScenarioDigest("code-479", "name-825");
        assertEquals(ScenarioDigestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScenarioDigest item = ScenarioDigests.newScenarioDigest("code-479", "name-825");
        try {
            item.moveTo(ScenarioDigestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioDigestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScenarioDigest item = ScenarioDigests.newScenarioDigest("code-479", "name-825");
        item.setStatus(ScenarioDigestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioDigestStatus.CREATED), "move");
    }
}
