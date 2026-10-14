package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceWindowTest {
    @Test
    void startsInPlanned() {
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("code-248", "title-322");
        assertEquals(AdaptiveStandalonePriceWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("code-248", "title-322");
        try {
            item.moveTo(AdaptiveStandalonePriceWindowStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveStandalonePriceWindowStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("code-248", "title-322");
        item.setStatus(AdaptiveStandalonePriceWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveStandalonePriceWindowStatus.PLANNED), "move");
    }
}
