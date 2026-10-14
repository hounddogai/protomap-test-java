package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnForecastRules {
    private StatutoryReturnForecastRules() {}

    public static StatutoryReturnForecastValidator defaultStatutoryReturnForecastValidator() {
        return new StatutoryReturnForecastValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnForecastApprovalLimitRangeRule(4.9, 366.1),
                        new StatutoryReturnForecastRequiredTitleRule("statutory return forecast needs this field"),
                        new StatutoryReturnForecastWindowDaysRangeRule(16, 64),
                        new StatutoryReturnForecastTitleLengthRule(32),
                        new StatutoryReturnForecastChecksumLengthRule(86400))));
    }
}
