package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotTest {
    @Test
    void startsInCreated() {
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("code-171", "name-24");
        assertEquals(SeasonalScenarioSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("code-171", "name-24");
        try {
            item.moveTo(SeasonalScenarioSnapshotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalScenarioSnapshotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("code-171", "name-24");
        item.setStatus(SeasonalScenarioSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalScenarioSnapshotStatus.CREATED), "move");
    }
}
