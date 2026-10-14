package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationForecastRules {
    private ReconciliationForecastRules() {}

    public static ReconciliationForecastValidator defaultReconciliationForecastValidator() {
        return new ReconciliationForecastValidator(
                new ArrayList<>(List.of(
                        new ReconciliationForecastInterestRateRangeRule(6.7, 2910.6),
                        new ReconciliationForecastScoreRangeRule(2.3, 1607.1),
                        new ReconciliationForecastAllowedLabelRule(new ArrayList<>(List.of("primary"))),
                        new ReconciliationForecastRequiredLabelRule("reconciliation forecast needs a value"),
                        new ReconciliationForecastRequiredTitleRule("reconciliation forecast needs a value"))));
    }
}
