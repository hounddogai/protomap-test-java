package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public final class DriverCheckpointRules {
    private DriverCheckpointRules() {}

    public static DriverCheckpointValidator defaultDriverCheckpointValidator() {
        return new DriverCheckpointValidator(
                new ArrayList<>(List.of(
                        new DriverCheckpointRequiredNameRule("driver checkpoint needs this field"),
                        new DriverCheckpointRequiredCodeRule("driver checkpoint needs an entry"),
                        new DriverCheckpointAllowedCodeRule(new ArrayList<>(List.of("pending", "global"))),
                        new DriverCheckpointDiscountRangeRule(2.7, 2880.2),
                        new DriverCheckpointRequiredChannelRule("driver checkpoint needs an entry"),
                        new DriverCheckpointUpdatedAtRangeRule(16, 32))));
    }
}
