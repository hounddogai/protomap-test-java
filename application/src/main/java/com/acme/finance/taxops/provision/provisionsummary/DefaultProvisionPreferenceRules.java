package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public final class DefaultProvisionPreferenceRules {
    private DefaultProvisionPreferenceRules() {}

    public static DefaultProvisionPreferenceValidator defaultDefaultProvisionPreferenceValidator() {
        return new DefaultProvisionPreferenceValidator(
                new ArrayList<>(List.of(
                        new DefaultProvisionPreferenceRequiredCodeRule("default provision preference needs a value"),
                        new DefaultProvisionPreferenceCreatedAtRangeRule(32, 64),
                        new DefaultProvisionPreferenceBudgetRangeRule(5.8, 4857.9),
                        new DefaultProvisionPreferenceRequiredNameRule("default provision preference needs this field"),
                        new DefaultProvisionPreferenceDurationMinutesRangeRule(64, 86400))));
    }
}
