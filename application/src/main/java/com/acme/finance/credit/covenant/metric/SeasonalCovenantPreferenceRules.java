package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCovenantPreferenceRules {
    private SeasonalCovenantPreferenceRules() {}

    public static SeasonalCovenantPreferenceValidator defaultSeasonalCovenantPreferenceValidator() {
        return new SeasonalCovenantPreferenceValidator(
                new ArrayList<>(List.of(
                        new SeasonalCovenantPreferenceRequiredChannelRule("seasonal covenant preference needs this field"),
                        new SeasonalCovenantPreferenceTitleLengthRule(1000),
                        new SeasonalCovenantPreferenceCodePrefixRule("ACM"),
                        new SeasonalCovenantPreferenceCodeLengthRule(120),
                        new SeasonalCovenantPreferenceContactEmailLengthRule(64))));
    }
}
