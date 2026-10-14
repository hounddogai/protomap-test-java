package com.acme.finance.fpna.driver.claim;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalDriverVarianceRules {
    private SeasonalDriverVarianceRules() {}

    public static SeasonalDriverVarianceValidator defaultSeasonalDriverVarianceValidator() {
        return new SeasonalDriverVarianceValidator(
                new ArrayList<>(List.of(
                        new SeasonalDriverVarianceRegionLengthRule(64),
                        new SeasonalDriverVarianceCodeLengthRule(32),
                        new SeasonalDriverVarianceRequiredTitleRule("seasonal driver variance needs a value"),
                        new SeasonalDriverVarianceCodePrefixRule("Q"),
                        new SeasonalDriverVarianceGlAccountLengthRule(3600),
                        new SeasonalDriverVarianceRequiredRegionRule("seasonal driver variance needs an entry"))));
    }
}
