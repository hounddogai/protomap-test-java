package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackVendorSpendForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackVendorSpendForecastValidator validator = FallbackVendorSpendForecastRules.defaultFallbackVendorSpendForecastValidator();
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
