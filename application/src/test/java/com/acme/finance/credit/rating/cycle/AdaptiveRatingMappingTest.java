package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingTest {
    @Test
    void startsInIdle() {
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("code-337", "name-253");
        assertEquals(AdaptiveRatingMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("code-337", "name-253");
        try {
            item.moveTo(AdaptiveRatingMappingStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRatingMappingStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("code-337", "name-253");
        item.setStatus(AdaptiveRatingMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRatingMappingStatus.IDLE), "move");
    }
}
