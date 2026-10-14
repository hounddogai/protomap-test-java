package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementAllocationRules {
    private RemeasurementAllocationRules() {}

    public static RemeasurementAllocationValidator defaultRemeasurementAllocationValidator() {
        return new RemeasurementAllocationValidator(
                new ArrayList<>(List.of(
                        new RemeasurementAllocationRequiredCodeRule("remeasurement allocation needs an entry"),
                        new RemeasurementAllocationGlAccountLengthRule(255),
                        new RemeasurementAllocationCodeLengthRule(80))));
    }
}
