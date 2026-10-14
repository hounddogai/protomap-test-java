package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalStandalonePriceSummaryTest {
    @Test
    void startsInDraft() {
        RegionalStandalonePriceSummary item = RegionalStandalonePriceSummaries.newRegionalStandalonePriceSummary("code-887", "label-329");
        assertEquals(RegionalStandalonePriceSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RegionalStandalonePriceSummary item = RegionalStandalonePriceSummaries.newRegionalStandalonePriceSummary("code-887", "label-329");
        try {
            item.moveTo(RegionalStandalonePriceSummaryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalStandalonePriceSummaryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalStandalonePriceSummary item = RegionalStandalonePriceSummaries.newRegionalStandalonePriceSummary("code-887", "label-329");
        item.setStatus(RegionalStandalonePriceSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalStandalonePriceSummaryStatus.DRAFT), "move");
    }
}
