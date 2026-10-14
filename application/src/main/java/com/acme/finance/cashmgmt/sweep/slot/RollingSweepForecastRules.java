package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public final class RollingSweepForecastRules {
    private RollingSweepForecastRules() {}

    public static RollingSweepForecastValidator defaultRollingSweepForecastValidator() {
        return new RollingSweepForecastValidator(
                new ArrayList<>(List.of(
                        new RollingSweepForecastLedgerCodeLengthRule(120),
                        new RollingSweepForecastArchivedGuardRule(7.7),
                        new RollingSweepForecastRequiredReviewerRule("rolling sweep forecast needs an entry"),
                        new RollingSweepForecastNameLengthRule(86400))));
    }
}
