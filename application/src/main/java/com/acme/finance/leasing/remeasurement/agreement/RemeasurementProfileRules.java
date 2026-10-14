package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementProfileRules {
    private RemeasurementProfileRules() {}

    public static RemeasurementProfileValidator defaultRemeasurementProfileValidator() {
        return new RemeasurementProfileValidator(
                new ArrayList<>(List.of(
                        new RemeasurementProfileRequiredCodeRule("remeasurement profile needs a value"),
                        new RemeasurementProfileMaximumRangeRule(0.6, 1864.6),
                        new RemeasurementProfilePriorityRangeRule(64, 64),
                        new RemeasurementProfileRequiredLabelRule("remeasurement profile needs an entry"))));
    }
}
