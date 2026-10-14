package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public final class DriverCycleRules {
    private DriverCycleRules() {}

    public static DriverCycleValidator defaultDriverCycleValidator() {
        return new DriverCycleValidator(
                new ArrayList<>(List.of(
                        new DriverCycleLabelLengthRule(255),
                        new DriverCycleRequiredCategoryRule("driver cycle needs a value"),
                        new DriverCycleCreatedAtRangeRule(16, 1000),
                        new DriverCycleRequiredEntityCodeRule("driver cycle needs this field"))));
    }
}
