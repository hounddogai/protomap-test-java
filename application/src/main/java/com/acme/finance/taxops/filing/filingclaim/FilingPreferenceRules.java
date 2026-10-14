package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public final class FilingPreferenceRules {
    private FilingPreferenceRules() {}

    public static FilingPreferenceValidator defaultFilingPreferenceValidator() {
        return new FilingPreferenceValidator(
                new ArrayList<>(List.of(
                        new FilingPreferenceCodePrefixRule("OPS"),
                        new FilingPreferenceWeightRangeRule(2.5, 2324.1),
                        new FilingPreferenceRequiredNameRule("filing preference needs an entry"),
                        new FilingPreferencePriorityRangeRule(16, 1000))));
    }
}
