package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTargetTest {
    @Test
    void startsInCreated() {
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("code-709", "title-20");
        assertEquals(StandalonePriceTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("code-709", "title-20");
        try {
            item.moveTo(StandalonePriceTargetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceTargetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("code-709", "title-20");
        item.setStatus(StandalonePriceTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceTargetStatus.CREATED), "move");
    }
}
