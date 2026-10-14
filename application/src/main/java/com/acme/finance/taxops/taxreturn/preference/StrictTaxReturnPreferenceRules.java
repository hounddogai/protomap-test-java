package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public final class StrictTaxReturnPreferenceRules {
    private StrictTaxReturnPreferenceRules() {}

    public static StrictTaxReturnPreferenceValidator defaultStrictTaxReturnPreferenceValidator() {
        return new StrictTaxReturnPreferenceValidator(
                new ArrayList<>(List.of(
                        new StrictTaxReturnPreferenceCategoryLengthRule(80),
                        new StrictTaxReturnPreferenceQuantityRangeRule(120, 255),
                        new StrictTaxReturnPreferenceNameLengthRule(3600))));
    }
}
