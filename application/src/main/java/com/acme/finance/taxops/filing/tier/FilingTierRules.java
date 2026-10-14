package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.List;

public final class FilingTierRules {
    private FilingTierRules() {}

    public static FilingTierValidator defaultFilingTierValidator() {
        return new FilingTierValidator(
                new ArrayList<>(List.of(
                        new FilingTierInterestRateRangeRule(3.7, 2677.5),
                        new FilingTierRateRangeRule(9.4, 3889.7),
                        new FilingTierRequiredCodeRule("filing tier needs an entry"),
                        new FilingTierNameLengthRule(80))));
    }
}
