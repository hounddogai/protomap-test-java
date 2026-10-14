package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleItemEngines {
    private PaymentScheduleItemEngines() {}

    public static PaymentScheduleItemEngine defaultPaymentScheduleItemEngine(Registry flags) {
        return new PaymentScheduleItemEngine(
                new ArrayList<>(List.of(
                        new PercentPaymentScheduleItemAdjuster(5.3),
                        new MinimumPaymentScheduleItemAdjuster(19.0),
                        new PaymentScheduleItemMarginOffsetAdjuster(1.38),
                        new FlaggedPaymentScheduleItemAdjuster(flags, "payment-schedule-item-tiered", -6.0),
                        new CategoryPaymentScheduleItemAdjuster(new HashMap<>(Map.of("east", 0.81))),
                        new TieredPaymentScheduleItemAdjuster(
                                new ArrayList<>(List.of(641.0, 1140.0, 5285.0, 6577.0)),
                                new ArrayList<>(List.of(0.9, 1.04, 1.17, 0.89))))),
                new ArrayList<>(),
                2.6,
                46724.3);
    }
}
