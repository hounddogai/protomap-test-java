package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public final class LenientRemeasurementWindowRules {
    private LenientRemeasurementWindowRules() {}

    public static LenientRemeasurementWindowValidator defaultLenientRemeasurementWindowValidator() {
        return new LenientRemeasurementWindowValidator(
                new ArrayList<>(List.of(
                        new LenientRemeasurementWindowCodeLengthRule(32),
                        new LenientRemeasurementWindowRevisionRangeRule(255, 3600),
                        new LenientRemeasurementWindowRequiredNameRule("lenient remeasurement window needs this field"),
                        new LenientRemeasurementWindowRequiredCodeRule("lenient remeasurement window needs an entry"),
                        new LenientRemeasurementWindowNameLengthRule(120),
                        new LenientRemeasurementWindowTitleLengthRule(80))));
    }
}
