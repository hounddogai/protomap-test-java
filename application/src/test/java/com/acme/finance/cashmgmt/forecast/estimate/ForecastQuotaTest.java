package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastQuotaTest {
    @Test
    void startsInOpen() {
        ForecastQuota item = ForecastQuotas.newForecastQuota("code-50", "title-43");
        assertEquals(ForecastQuotaStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ForecastQuota item = ForecastQuotas.newForecastQuota("code-50", "title-43");
        try {
            item.moveTo(ForecastQuotaStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastQuotaStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ForecastQuota item = ForecastQuotas.newForecastQuota("code-50", "title-43");
        item.setStatus(ForecastQuotaStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastQuotaStatus.OPEN), "move");
    }
}
