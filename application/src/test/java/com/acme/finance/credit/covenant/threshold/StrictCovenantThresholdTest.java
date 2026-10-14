package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdTest {
    @Test
    void startsInCreated() {
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("code-32", "name-687");
        assertEquals(StrictCovenantThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("code-32", "name-687");
        try {
            item.moveTo(StrictCovenantThresholdStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictCovenantThresholdStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("code-32", "name-687");
        item.setStatus(StrictCovenantThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictCovenantThresholdStatus.CREATED), "move");
    }
}
