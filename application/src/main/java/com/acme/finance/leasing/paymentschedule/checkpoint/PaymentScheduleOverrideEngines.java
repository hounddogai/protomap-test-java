package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleOverrideEngines {
    private PaymentScheduleOverrideEngines() {}

    public static PaymentScheduleOverrideEngine defaultPaymentScheduleOverrideEngine(Registry flags) {
        return new PaymentScheduleOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedPaymentScheduleOverrideAdjuster(flags, "payment-schedule-override-strict", 4.9),
                        new CountryPaymentScheduleOverrideAdjuster(new HashMap<>(Map.of("west", 1.27, "south", 1.33))),
                        new TieredPaymentScheduleOverrideAdjuster(
                                new ArrayList<>(List.of(342.0, 4292.0, 4586.0, 7178.0)),
                                new ArrayList<>(List.of(0.82, 0.9, 1.0, 1.02))),
                        new RoundingPaymentScheduleOverrideAdjuster(0.5))),
                new ArrayList<>(),
                2.2,
                36346.0);
    }
}
