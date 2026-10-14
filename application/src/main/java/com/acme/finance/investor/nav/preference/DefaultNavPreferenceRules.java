package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public final class DefaultNavPreferenceRules {
    private DefaultNavPreferenceRules() {}

    public static DefaultNavPreferenceValidator defaultDefaultNavPreferenceValidator() {
        return new DefaultNavPreferenceValidator(
                new ArrayList<>(List.of(
                        new DefaultNavPreferenceRequiredLabelRule("default nav preference needs an entry"),
                        new DefaultNavPreferenceValueDateRangeRule(64, 3600),
                        new DefaultNavPreferenceAllowedCodeRule(new ArrayList<>()),
                        new DefaultNavPreferenceLabelLengthRule(64),
                        new DefaultNavPreferenceRequiredCodeRule("default nav preference needs a value"))));
    }
}
