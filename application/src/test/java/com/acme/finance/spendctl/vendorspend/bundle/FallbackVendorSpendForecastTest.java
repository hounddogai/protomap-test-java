package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendForecastTest {
    @Test
    void startsInIdle() {
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("code-458", "name-329");
        assertEquals(FallbackVendorSpendForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("code-458", "name-329");
        try {
            item.moveTo(FallbackVendorSpendForecastStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackVendorSpendForecastStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("code-458", "name-329");
        item.setStatus(FallbackVendorSpendForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackVendorSpendForecastStatus.IDLE), "move");
    }
}
