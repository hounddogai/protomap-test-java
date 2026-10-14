package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public final class PaymentSchedulePlanEngines {
    private PaymentSchedulePlanEngines() {}

    public static PaymentSchedulePlanEngine defaultPaymentSchedulePlanEngine() {
        return new PaymentSchedulePlanEngine(
                new ArrayList<>(List.of(
                        new PaymentSchedulePlanDurationMinutesOffsetAdjuster(0.91),
                        new CapPaymentSchedulePlanAdjuster(49537.0),
                        new MinimumPaymentSchedulePlanAdjuster(44.5))),
                new ArrayList<>(),
                3.1,
                7044.6);
    }
}
