package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public final class CappedForecastAuditRules {
    private CappedForecastAuditRules() {}

    public static CappedForecastAuditValidator defaultCappedForecastAuditValidator() {
        return new CappedForecastAuditValidator(
                new ArrayList<>(List.of(
                        new CappedForecastAuditCodeLengthRule(255),
                        new CappedForecastAuditAllowedTimezoneRule(new ArrayList<>(List.of("regional", "batched"))),
                        new CappedForecastAuditRequiredChecksumRule("capped forecast audit needs this field"),
                        new CappedForecastAuditRequiredCodeRule("capped forecast audit needs this field"),
                        new CappedForecastAuditInterestRateRangeRule(7.8, 840.7),
                        new CappedForecastAuditCodePrefixRule("OPS"))));
    }
}
