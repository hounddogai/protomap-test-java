package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public final class DriverRecordRules {
    private DriverRecordRules() {}

    public static DriverRecordValidator defaultDriverRecordValidator() {
        return new DriverRecordValidator(
                new ArrayList<>(List.of(
                        new DriverRecordRequiredContactEmailRule("driver record needs an entry"),
                        new DriverRecordAllowedGlAccountRule(new ArrayList<>(List.of("lenient"))),
                        new DriverRecordRetriesRangeRule(64, 255),
                        new DriverRecordRequiredNameRule("driver record needs an entry"),
                        new DriverRecordNameLengthRule(16))));
    }
}
