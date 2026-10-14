package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingClaimRules {
    private SeasonalFilingClaimRules() {}

    public static SeasonalFilingClaimValidator defaultSeasonalFilingClaimValidator() {
        return new SeasonalFilingClaimValidator(
                new ArrayList<>(List.of(
                        new SeasonalFilingClaimCodePrefixRule("OPS"),
                        new SeasonalFilingClaimRequiredExternalRefRule("seasonal filing claim needs this field"),
                        new SeasonalFilingClaimRequiredCodeRule("seasonal filing claim needs a value"),
                        new SeasonalFilingClaimFxRateRangeRule(2.8, 3515.8),
                        new SeasonalFilingClaimNameLengthRule(64))));
    }
}
