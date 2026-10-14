package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceMappingTest {
    @Test
    void startsInOpen() {
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("code-938", "title-431");
        assertEquals(StandalonePriceMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("code-938", "title-431");
        try {
            item.moveTo(StandalonePriceMappingStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceMappingStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("code-938", "title-431");
        item.setStatus(StandalonePriceMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceMappingStatus.OPEN), "move");
    }
}
