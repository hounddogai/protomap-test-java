package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnForecastRules {
    private TaxReturnForecastRules() {}

    public static TaxReturnForecastValidator defaultTaxReturnForecastValidator() {
        return new TaxReturnForecastValidator(
                new ArrayList<>(List.of(
                        new TaxReturnForecastCodePrefixRule("REF"),
                        new TaxReturnForecastApprovedGuardRule(3.1),
                        new TaxReturnForecastDiscountRangeRule(2.4, 1706.3))));
    }
}
