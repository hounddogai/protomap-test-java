package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public final class TieredRemeasurementAdjustmentRules {
    private TieredRemeasurementAdjustmentRules() {}

    public static TieredRemeasurementAdjustmentValidator defaultTieredRemeasurementAdjustmentValidator() {
        return new TieredRemeasurementAdjustmentValidator(
                new ArrayList<>(List.of(
                        new TieredRemeasurementAdjustmentBookingDateRangeRule(1000, 86400),
                        new TieredRemeasurementAdjustmentRequiredPhoneRule("tiered remeasurement adjustment needs this field"),
                        new TieredRemeasurementAdjustmentRequiredNameRule("tiered remeasurement adjustment needs a value"),
                        new TieredRemeasurementAdjustmentSourceLengthRule(32),
                        new TieredRemeasurementAdjustmentPhoneLengthRule(80),
                        new TieredRemeasurementAdjustmentRequiredSourceRule("tiered remeasurement adjustment needs a value"))));
    }
}
