package com.acme.finance.leasing.remeasurement.slot;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementSlotRules {
    private RemeasurementSlotRules() {}

    public static RemeasurementSlotValidator defaultRemeasurementSlotValidator() {
        return new RemeasurementSlotValidator(
                new ArrayList<>(List.of(
                        new RemeasurementSlotDurationMinutesRangeRule(32, 120),
                        new RemeasurementSlotAllowedGlAccountRule(new ArrayList<>(List.of("regional"))),
                        new RemeasurementSlotExposureRangeRule(6.2, 4564.0),
                        new RemeasurementSlotCodePrefixRule("ACM"))));
    }
}
