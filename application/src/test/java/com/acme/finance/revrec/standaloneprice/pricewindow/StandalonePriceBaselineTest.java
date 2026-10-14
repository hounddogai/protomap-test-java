package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceBaselineTest {
    @Test
    void startsInOpen() {
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("code-662", "name-853");
        assertEquals(StandalonePriceBaselineStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("code-662", "name-853");
        try {
            item.moveTo(StandalonePriceBaselineStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceBaselineStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("code-662", "name-853");
        item.setStatus(StandalonePriceBaselineStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceBaselineStatus.OPEN), "move");
    }
}
