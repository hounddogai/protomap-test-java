package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class StrictFilingForecastRules {
    private StrictFilingForecastRules() {}

    public static StrictFilingForecastValidator defaultStrictFilingForecastValidator() {
        return new StrictFilingForecastValidator(
                new ArrayList<>(List.of(
                        new StrictFilingForecastRequiredCodeRule("strict filing forecast needs an entry"),
                        new StrictFilingForecastSequenceRangeRule(120, 86400),
                        new StrictFilingForecastCreatedAtRangeRule(32, 3600))));
    }
}
