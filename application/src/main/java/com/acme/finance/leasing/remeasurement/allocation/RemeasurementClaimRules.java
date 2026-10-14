package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementClaimRules {
    private RemeasurementClaimRules() {}

    public static RemeasurementClaimValidator defaultRemeasurementClaimValidator() {
        return new RemeasurementClaimValidator(
                new ArrayList<>(List.of(
                        new RemeasurementClaimCategoryLengthRule(16),
                        new RemeasurementClaimCreatedAtRangeRule(32, 64),
                        new RemeasurementClaimCodePrefixRule("Q"),
                        new RemeasurementClaimLimitRangeRule(1000, 1000),
                        new RemeasurementClaimRequiredCategoryRule("remeasurement claim needs a value"),
                        new RemeasurementClaimRequiredDescriptionRule("remeasurement claim needs an entry"))));
    }
}
