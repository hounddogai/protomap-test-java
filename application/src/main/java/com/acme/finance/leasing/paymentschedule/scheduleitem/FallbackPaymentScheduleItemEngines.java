package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPaymentScheduleItemEngines {
    private FallbackPaymentScheduleItemEngines() {}

    public static FallbackPaymentScheduleItemEngine defaultFallbackPaymentScheduleItemEngine(Registry flags) {
        return new FallbackPaymentScheduleItemEngine(
                new ArrayList<>(List.of(
                        new CountryFallbackPaymentScheduleItemAdjuster(new HashMap<>(Map.of("retail", 0.71))),
                        new PercentFallbackPaymentScheduleItemAdjuster(17.6),
                        new FallbackPaymentScheduleItemEndsAtOffsetAdjuster(1.29),
                        new MinimumFallbackPaymentScheduleItemAdjuster(13.9),
                        new FlaggedFallbackPaymentScheduleItemAdjuster(flags, "fallback-payment-schedule-item-rolling", -7.7))),
                new ArrayList<>(),
                5.0,
                77541.9);
    }
}
