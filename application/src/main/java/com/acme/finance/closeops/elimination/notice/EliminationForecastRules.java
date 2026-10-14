package com.acme.finance.closeops.elimination.notice;

import java.util.ArrayList;
import java.util.List;

public final class EliminationForecastRules {
    private EliminationForecastRules() {}

    public static EliminationForecastValidator defaultEliminationForecastValidator() {
        return new EliminationForecastValidator(
                new ArrayList<>(List.of(
                        new EliminationForecastCodeLengthRule(120),
                        new EliminationForecastRequiredCodeRule("elimination forecast needs a value"),
                        new EliminationForecastWindowDaysRangeRule(16, 16),
                        new EliminationForecastRequiredLedgerCodeRule("elimination forecast needs an entry"),
                        new EliminationForecastRequiredContactEmailRule("elimination forecast needs this field"))));
    }
}
