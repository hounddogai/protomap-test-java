package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackVendorSpendForecastRules {
    private FallbackVendorSpendForecastRules() {}

    public static FallbackVendorSpendForecastValidator defaultFallbackVendorSpendForecastValidator() {
        return new FallbackVendorSpendForecastValidator(
                new ArrayList<>(List.of(
                        new FallbackVendorSpendForecastCodePrefixRule("ACM"),
                        new FallbackVendorSpendForecastVersionRangeRule(32, 64),
                        new FallbackVendorSpendForecastCodeLengthRule(255),
                        new FallbackVendorSpendForecastPinnedGuardRule(255),
                        new FallbackVendorSpendForecastAllowedNameRule(new ArrayList<>(List.of("strict"))))));
    }
}
