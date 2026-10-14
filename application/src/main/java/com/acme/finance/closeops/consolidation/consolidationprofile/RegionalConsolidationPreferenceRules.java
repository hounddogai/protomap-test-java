package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public final class RegionalConsolidationPreferenceRules {
    private RegionalConsolidationPreferenceRules() {}

    public static RegionalConsolidationPreferenceValidator defaultRegionalConsolidationPreferenceValidator() {
        return new RegionalConsolidationPreferenceValidator(
                new ArrayList<>(List.of(
                        new RegionalConsolidationPreferenceAllowedCountryRule(new ArrayList<>(List.of("capped", "legacy"))),
                        new RegionalConsolidationPreferenceCapacityRangeRule(16, 1000),
                        new RegionalConsolidationPreferenceCodeLengthRule(86400),
                        new RegionalConsolidationPreferenceInterestRateRangeRule(4.0, 2681.5))));
    }
}
