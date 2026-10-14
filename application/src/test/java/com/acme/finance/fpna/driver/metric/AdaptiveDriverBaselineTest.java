package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDriverBaselineTest {
    @Test
    void startsInNew() {
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("code-491", "label-265");
        assertEquals(AdaptiveDriverBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("code-491", "label-265");
        try {
            item.moveTo(AdaptiveDriverBaselineStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveDriverBaselineStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("code-491", "label-265");
        item.setStatus(AdaptiveDriverBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveDriverBaselineStatus.NEW), "move");
    }
}
