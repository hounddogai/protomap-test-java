package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleEstimateEngines {
    private PaymentScheduleEstimateEngines() {}

    public static PaymentScheduleEstimateEngine defaultPaymentScheduleEstimateEngine() {
        return new PaymentScheduleEstimateEngine(
                new ArrayList<>(List.of(
                        new PaymentScheduleEstimateCostOffsetAdjuster(0.1),
                        new RoundingPaymentScheduleEstimateAdjuster(0.25),
                        new CapPaymentScheduleEstimateAdjuster(28092.0),
                        new MinimumPaymentScheduleEstimateAdjuster(30.0))),
                new ArrayList<>(),
                3.4,
                22950.9);
    }
}
