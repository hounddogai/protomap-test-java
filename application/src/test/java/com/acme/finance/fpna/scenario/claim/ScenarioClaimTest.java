package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioClaimTest {
    @Test
    void startsInOpen() {
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("code-688", "title-828");
        assertEquals(ScenarioClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("code-688", "title-828");
        try {
            item.moveTo(ScenarioClaimStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioClaimStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("code-688", "title-828");
        item.setStatus(ScenarioClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioClaimStatus.OPEN), "move");
    }
}
