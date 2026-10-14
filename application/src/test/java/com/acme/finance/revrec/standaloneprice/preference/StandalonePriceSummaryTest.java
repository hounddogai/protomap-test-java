package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSummaryTest {
    @Test
    void startsInProposed() {
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("code-536", "name-946");
        assertEquals(StandalonePriceSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("code-536", "name-946");
        try {
            item.moveTo(StandalonePriceSummaryStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceSummaryStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("code-536", "name-946");
        item.setStatus(StandalonePriceSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceSummaryStatus.PROPOSED), "move");
    }
}
