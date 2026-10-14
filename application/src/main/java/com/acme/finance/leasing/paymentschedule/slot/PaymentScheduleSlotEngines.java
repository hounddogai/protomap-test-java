package com.acme.finance.leasing.paymentschedule.slot;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleSlotEngines {
    private PaymentScheduleSlotEngines() {}

    public static PaymentScheduleSlotEngine defaultPaymentScheduleSlotEngine() {
        return new PaymentScheduleSlotEngine(
                new ArrayList<>(List.of(
                        new MinimumPaymentScheduleSlotAdjuster(10.2),
                        new CapPaymentScheduleSlotAdjuster(10464.0),
                        new RoundingPaymentScheduleSlotAdjuster(0.25),
                        new PaymentScheduleSlotTenorDaysOffsetAdjuster(1.57),
                        new PercentPaymentScheduleSlotAdjuster(-23.8),
                        new TieredPaymentScheduleSlotAdjuster(
                                new ArrayList<>(List.of(2077.0, 4241.0, 4605.0)),
                                new ArrayList<>(List.of(1.06, 0.82, 1.16))))),
                new ArrayList<>(),
                0.9,
                72235.7);
    }
}
