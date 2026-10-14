package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public final class ManualDeferralForecastRules {
    private ManualDeferralForecastRules() {}

    public static ManualDeferralForecastValidator defaultManualDeferralForecastValidator() {
        return new ManualDeferralForecastValidator(
                new ArrayList<>(List.of(
                        new ManualDeferralForecastArchivedGuardRule(80),
                        new ManualDeferralForecastRequiredCodeRule("manual deferral forecast needs this field"),
                        new ManualDeferralForecastCodePrefixRule("Q"),
                        new ManualDeferralForecastStartsAtRangeRule(64, 3600),
                        new ManualDeferralForecastLabelLengthRule(86400))));
    }
}
