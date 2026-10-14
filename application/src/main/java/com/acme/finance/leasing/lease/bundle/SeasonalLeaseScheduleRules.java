package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalLeaseScheduleRules {
    private SeasonalLeaseScheduleRules() {}

    public static SeasonalLeaseScheduleValidator defaultSeasonalLeaseScheduleValidator() {
        return new SeasonalLeaseScheduleValidator(
                new ArrayList<>(List.of(
                        new SeasonalLeaseScheduleRateRangeRule(1.7, 1251.8),
                        new SeasonalLeaseScheduleRequiredCodeRule("seasonal lease schedule needs an entry"),
                        new SeasonalLeaseScheduleCounterpartyLengthRule(3600),
                        new SeasonalLeaseScheduleRetriesRangeRule(120, 120))));
    }
}
