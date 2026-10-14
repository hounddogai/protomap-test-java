package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioBundleTest {
    @Test
    void startsInProposed() {
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("code-211", "title-3");
        assertEquals(RollingScenarioBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("code-211", "title-3");
        try {
            item.moveTo(RollingScenarioBundleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingScenarioBundleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("code-211", "title-3");
        item.setStatus(RollingScenarioBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingScenarioBundleStatus.PROPOSED), "move");
    }
}
