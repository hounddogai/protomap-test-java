package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowTest {
    @Test
    void startsInOpen() {
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("code-376", "label-810");
        assertEquals(AdaptiveDriverWindowStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("code-376", "label-810");
        try {
            item.moveTo(AdaptiveDriverWindowStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveDriverWindowStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("code-376", "label-810");
        item.setStatus(AdaptiveDriverWindowStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveDriverWindowStatus.OPEN), "move");
    }
}
