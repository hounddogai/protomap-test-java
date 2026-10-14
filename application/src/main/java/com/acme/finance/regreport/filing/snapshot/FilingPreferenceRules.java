package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class FilingPreferenceRules {
    private FilingPreferenceRules() {}

    public static FilingPreferenceValidator defaultFilingPreferenceValidator() {
        return new FilingPreferenceValidator(
                new ArrayList<>(List.of(
                        new FilingPreferenceLimitRangeRule(120, 1000),
                        new FilingPreferenceLabelLengthRule(86400),
                        new FilingPreferenceCountryLengthRule(64))));
    }
}
