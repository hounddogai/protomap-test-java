package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DriverMappingRules {
    private DriverMappingRules() {}

    public static DriverMappingValidator defaultDriverMappingValidator() {
        return new DriverMappingValidator(
                new ArrayList<>(List.of(
                        new DriverMappingRequiredCodeRule("driver mapping needs this field"),
                        new DriverMappingRequiredExternalRefRule("driver mapping needs an entry"),
                        new DriverMappingCostRangeRule(8.1, 1960.8))));
    }
}
