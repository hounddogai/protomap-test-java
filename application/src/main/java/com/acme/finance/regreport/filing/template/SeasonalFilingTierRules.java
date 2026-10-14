package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingTierRules {
    private SeasonalFilingTierRules() {}

    public static SeasonalFilingTierValidator defaultSeasonalFilingTierValidator() {
        return new SeasonalFilingTierValidator(
                new ArrayList<>(List.of(
                        new SeasonalFilingTierRetriesRangeRule(80, 1000),
                        new SeasonalFilingTierRequiredLabelRule("seasonal filing tier needs this field"),
                        new SeasonalFilingTierCodeLengthRule(120),
                        new SeasonalFilingTierRequiredCodeRule("seasonal filing tier needs a value"),
                        new SeasonalFilingTierPhoneLengthRule(255),
                        new SeasonalFilingTierAllowedCodeRule(new ArrayList<>(List.of("manual", "batched"))))));
    }
}
