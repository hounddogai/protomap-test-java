package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryTest {
    @Test
    void startsInRequested() {
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("code-516", "title-321");
        assertEquals(AdaptiveNexusSummaryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("code-516", "title-321");
        try {
            item.moveTo(AdaptiveNexusSummaryStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveNexusSummaryStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("code-516", "title-321");
        item.setStatus(AdaptiveNexusSummaryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveNexusSummaryStatus.REQUESTED), "move");
    }
}
