package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingForecastTest {
    @Test
    void startsInIdle() {
        BillingForecast item = BillingForecasts.newBillingForecast("code-361", "title-91");
        assertEquals(BillingForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        BillingForecast item = BillingForecasts.newBillingForecast("code-361", "title-91");
        try {
            item.moveTo(BillingForecastStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingForecastStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BillingForecast item = BillingForecasts.newBillingForecast("code-361", "title-91");
        item.setStatus(BillingForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingForecastStatus.IDLE), "move");
    }
}
