package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleExceptionEngines {
    private PaymentScheduleExceptionEngines() {}

    public static PaymentScheduleExceptionEngine defaultPaymentScheduleExceptionEngine(Registry flags) {
        return new PaymentScheduleExceptionEngine(
                new ArrayList<>(List.of(
                        new UnitPaymentScheduleExceptionAdjuster(
                                new HashMap<>(Map.of("online", 0.96, "central", 0.91, "south", 1.07))),
                        new MinimumPaymentScheduleExceptionAdjuster(0.2),
                        new PercentPaymentScheduleExceptionAdjuster(-2.1),
                        new FlaggedPaymentScheduleExceptionAdjuster(flags, "payment-schedule-exception-adaptive", -1.3),
                        new PaymentScheduleExceptionBookingDateOffsetAdjuster(0.26),
                        new CapPaymentScheduleExceptionAdjuster(48314.0))),
                new ArrayList<>(),
                3.0,
                38525.3);
    }
}
