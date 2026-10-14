package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public final class RollingJournalForecastRules {
    private RollingJournalForecastRules() {}

    public static RollingJournalForecastValidator defaultRollingJournalForecastValidator() {
        return new RollingJournalForecastValidator(
                new ArrayList<>(List.of(
                        new RollingJournalForecastChecksumLengthRule(120),
                        new RollingJournalForecastRequiredChecksumRule("rolling journal forecast needs this field"),
                        new RollingJournalForecastNameLengthRule(86400))));
    }
}
