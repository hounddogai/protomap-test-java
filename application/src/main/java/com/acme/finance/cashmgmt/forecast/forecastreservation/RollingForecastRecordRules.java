package com.acme.finance.cashmgmt.forecast.forecastreservation;

import java.util.ArrayList;
import java.util.List;

public final class RollingForecastRecordRules {
    private RollingForecastRecordRules() {}

    public static RollingForecastRecordValidator defaultRollingForecastRecordValidator() {
        return new RollingForecastRecordValidator(
                new ArrayList<>(List.of(
                        new RollingForecastRecordRequiredCodeRule("rolling forecast record needs a value"),
                        new RollingForecastRecordRequiredChecksumRule("rolling forecast record needs a value"),
                        new RollingForecastRecordChecksumLengthRule(32),
                        new RollingForecastRecordRequiredLedgerCodeRule("rolling forecast record needs an entry"),
                        new RollingForecastRecordTaxRateRangeRule(2.1, 2363.0),
                        new RollingForecastRecordCodeLengthRule(32))));
    }
}
