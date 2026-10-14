package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendForecastVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        FallbackVendorSpendForecastVersionRangeRule rule = new FallbackVendorSpendForecastVersionRangeRule(255, 3600);
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
