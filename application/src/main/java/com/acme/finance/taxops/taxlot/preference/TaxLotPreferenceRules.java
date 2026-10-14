package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotPreferenceRules {
    private TaxLotPreferenceRules() {}

    public static TaxLotPreferenceValidator defaultTaxLotPreferenceValidator() {
        return new TaxLotPreferenceValidator(
                new ArrayList<>(List.of(
                        new TaxLotPreferenceRequiredExternalRefRule("tax lot preference needs this field"),
                        new TaxLotPreferenceInterestRateRangeRule(6.4, 615.4),
                        new TaxLotPreferenceAllowedTitleRule(new ArrayList<>(List.of("global", "legacy"))))));
    }
}
