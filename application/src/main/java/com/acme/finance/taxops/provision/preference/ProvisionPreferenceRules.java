package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionPreferenceRules {
    private ProvisionPreferenceRules() {}

    public static ProvisionPreferenceValidator defaultProvisionPreferenceValidator() {
        return new ProvisionPreferenceValidator(
                new ArrayList<>(List.of(
                        new ProvisionPreferenceAllowedTitleRule(new ArrayList<>(List.of("adaptive", "tiered", "regional"))),
                        new ProvisionPreferenceSequenceRangeRule(80, 1000),
                        new ProvisionPreferenceChannelLengthRule(64),
                        new ProvisionPreferenceMaximumRangeRule(7.5, 2093.6),
                        new ProvisionPreferenceTitleLengthRule(3600),
                        new ProvisionPreferenceRequiredChannelRule("provision preference needs this field"))));
    }
}
