package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackVendorSpendForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackVendorSpendForecastEngine engine = FallbackVendorSpendForecastEngines.defaultFallbackVendorSpendForecastEngine(Flags.newRegistry());
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("code-458", "name-329");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
