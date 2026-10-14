package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public final class PendingForecastSlotRules {
    private PendingForecastSlotRules() {}

    public static PendingForecastSlotValidator defaultPendingForecastSlotValidator() {
        return new PendingForecastSlotValidator(
                new ArrayList<>(List.of(
                        new PendingForecastSlotRequiredCodeRule("pending forecast slot needs this field"),
                        new PendingForecastSlotRequiredSegmentRule("pending forecast slot needs an entry"),
                        new PendingForecastSlotSegmentLengthRule(80),
                        new PendingForecastSlotBookingDateRangeRule(255, 1000),
                        new PendingForecastSlotCodePrefixRule("Q"))));
    }
}
