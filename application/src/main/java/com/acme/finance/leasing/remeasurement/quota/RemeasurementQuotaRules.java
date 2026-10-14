package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementQuotaRules {
    private RemeasurementQuotaRules() {}

    public static RemeasurementQuotaValidator defaultRemeasurementQuotaValidator() {
        return new RemeasurementQuotaValidator(
                new ArrayList<>(List.of(
                        new RemeasurementQuotaCapacityRangeRule(64, 1000),
                        new RemeasurementQuotaExposureRangeRule(5.9, 3180.9),
                        new RemeasurementQuotaRequiredCategoryRule("remeasurement quota needs a value"))));
    }
}
