package com.acme.finance.fpna.scenario.scenariobundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientScenarioBundleTest {
    @Test
    void startsInRequested() {
        LenientScenarioBundle item = LenientScenarioBundles.newLenientScenarioBundle("code-877", "name-216");
        assertEquals(LenientScenarioBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        LenientScenarioBundle item = LenientScenarioBundles.newLenientScenarioBundle("code-877", "name-216");
        try {
            item.moveTo(LenientScenarioBundleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientScenarioBundleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LenientScenarioBundle item = LenientScenarioBundles.newLenientScenarioBundle("code-877", "name-216");
        item.setStatus(LenientScenarioBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientScenarioBundleStatus.REQUESTED), "move");
    }
}
