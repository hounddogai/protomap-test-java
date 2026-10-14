package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public final class FallbackTaxLotForecastRules {
    private FallbackTaxLotForecastRules() {}

    public static FallbackTaxLotForecastValidator defaultFallbackTaxLotForecastValidator() {
        return new FallbackTaxLotForecastValidator(
                new ArrayList<>(List.of(
                        new FallbackTaxLotForecastStartsAtRangeRule(80, 86400),
                        new FallbackTaxLotForecastOwnerIdLengthRule(32),
                        new FallbackTaxLotForecastAllowedCodeRule(new ArrayList<>()),
                        new FallbackTaxLotForecastRequiredTitleRule("fallback tax lot forecast needs an entry"),
                        new FallbackTaxLotForecastMinimumRangeRule(2.8, 3951.8))));
    }
}
