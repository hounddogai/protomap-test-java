package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public final class LenientRemeasurementRollupRules {
    private LenientRemeasurementRollupRules() {}

    public static LenientRemeasurementRollupValidator defaultLenientRemeasurementRollupValidator() {
        return new LenientRemeasurementRollupValidator(
                new ArrayList<>(List.of(
                        new LenientRemeasurementRollupBudgetRangeRule(3.0, 1929.0),
                        new LenientRemeasurementRollupRequiredCodeRule("lenient remeasurement rollup needs this field"),
                        new LenientRemeasurementRollupUpdatedAtRangeRule(32, 80),
                        new LenientRemeasurementRollupCodeLengthRule(120),
                        new LenientRemeasurementRollupCodePrefixRule("OPS"))));
    }
}
