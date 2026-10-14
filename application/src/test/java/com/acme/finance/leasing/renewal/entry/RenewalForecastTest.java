package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalForecastTest {
    @Test
    void startsInCreated() {
        RenewalForecast item = RenewalForecasts.newRenewalForecast("code-42", "label-400");
        assertEquals(RenewalForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RenewalForecast item = RenewalForecasts.newRenewalForecast("code-42", "label-400");
        try {
            item.moveTo(RenewalForecastStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalForecastStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RenewalForecast item = RenewalForecasts.newRenewalForecast("code-42", "label-400");
        item.setStatus(RenewalForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalForecastStatus.CREATED), "move");
    }
}
