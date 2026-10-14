package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleAllocationEngines {
    private PaymentScheduleAllocationEngines() {}

    public static PaymentScheduleAllocationEngine defaultPaymentScheduleAllocationEngine() {
        return new PaymentScheduleAllocationEngine(
                new ArrayList<>(List.of(
                        new MinimumPaymentScheduleAllocationAdjuster(2.3),
                        new UnitPaymentScheduleAllocationAdjuster(new HashMap<>(Map.of("retail", 1.21, "south", 0.78))),
                        new CapPaymentScheduleAllocationAdjuster(44619.0),
                        new RoundingPaymentScheduleAllocationAdjuster(0.05))),
                new ArrayList<>(),
                4.5,
                62380.2);
    }
}
