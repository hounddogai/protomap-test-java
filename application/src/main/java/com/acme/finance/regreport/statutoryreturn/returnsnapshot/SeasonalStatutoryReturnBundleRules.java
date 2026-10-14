package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalStatutoryReturnBundleRules {
    private SeasonalStatutoryReturnBundleRules() {}

    public static SeasonalStatutoryReturnBundleValidator defaultSeasonalStatutoryReturnBundleValidator() {
        return new SeasonalStatutoryReturnBundleValidator(
                new ArrayList<>(List.of(
                        new SeasonalStatutoryReturnBundleCodePrefixRule("X"),
                        new SeasonalStatutoryReturnBundleCodeLengthRule(1000),
                        new SeasonalStatutoryReturnBundleDurationMinutesRangeRule(1000, 1000))));
    }
}
