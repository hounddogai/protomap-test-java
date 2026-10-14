package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalDriverVarianceTest {
    @Test
    void startsInPlanned() {
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("code-149", "title-252");
        assertEquals(SeasonalDriverVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("code-149", "title-252");
        try {
            item.moveTo(SeasonalDriverVarianceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalDriverVarianceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("code-149", "title-252");
        item.setStatus(SeasonalDriverVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalDriverVarianceStatus.PLANNED), "move");
    }
}
