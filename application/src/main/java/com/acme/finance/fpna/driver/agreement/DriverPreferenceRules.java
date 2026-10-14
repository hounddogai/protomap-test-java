package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DriverPreferenceRules {
    private DriverPreferenceRules() {}

    public static DriverPreferenceValidator defaultDriverPreferenceValidator() {
        return new DriverPreferenceValidator(
                new ArrayList<>(List.of(
                        new DriverPreferenceRequiredCodeRule("driver preference needs this field"),
                        new DriverPreferenceLabelLengthRule(120),
                        new DriverPreferenceCodePrefixRule("X"))));
    }
}
