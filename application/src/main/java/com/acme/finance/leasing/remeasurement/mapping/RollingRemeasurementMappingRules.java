package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public final class RollingRemeasurementMappingRules {
    private RollingRemeasurementMappingRules() {}

    public static RollingRemeasurementMappingValidator defaultRollingRemeasurementMappingValidator() {
        return new RollingRemeasurementMappingValidator(
                new ArrayList<>(List.of(
                        new RollingRemeasurementMappingTaxRateRangeRule(7.5, 3833.6),
                        new RollingRemeasurementMappingRequiredCodeRule("rolling remeasurement mapping needs an entry"),
                        new RollingRemeasurementMappingRequiredNameRule("rolling remeasurement mapping needs a value"),
                        new RollingRemeasurementMappingSequenceRangeRule(1000, 1000),
                        new RollingRemeasurementMappingRequiredChecksumRule("rolling remeasurement mapping needs this field"),
                        new RollingRemeasurementMappingCodePrefixRule("X"))));
    }
}
