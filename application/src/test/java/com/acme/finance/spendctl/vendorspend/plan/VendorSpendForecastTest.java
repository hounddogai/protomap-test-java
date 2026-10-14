package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendForecastTest {
    @Test
    void startsInNew() {
        VendorSpendForecast item = VendorSpendForecasts.newVendorSpendForecast("code-339", "title-8");
        assertEquals(VendorSpendForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        VendorSpendForecast item = VendorSpendForecasts.newVendorSpendForecast("code-339", "title-8");
        try {
            item.moveTo(VendorSpendForecastStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendForecastStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VendorSpendForecast item = VendorSpendForecasts.newVendorSpendForecast("code-339", "title-8");
        item.setStatus(VendorSpendForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendForecastStatus.NEW), "move");
    }
}
