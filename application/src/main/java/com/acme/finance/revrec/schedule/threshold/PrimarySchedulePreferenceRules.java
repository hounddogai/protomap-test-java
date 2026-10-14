package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySchedulePreferenceRules {
    private PrimarySchedulePreferenceRules() {}

    public static PrimarySchedulePreferenceValidator defaultPrimarySchedulePreferenceValidator() {
        return new PrimarySchedulePreferenceValidator(
                new ArrayList<>(List.of(
                        new PrimarySchedulePreferencePhoneLengthRule(32),
                        new PrimarySchedulePreferenceRequiredCodeRule("primary schedule preference needs an entry"),
                        new PrimarySchedulePreferenceRequiredPhoneRule("primary schedule preference needs a value"),
                        new PrimarySchedulePreferenceRequiredTitleRule("primary schedule preference needs an entry"))));
    }
}
