package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleBundleEngines {
    private PaymentScheduleBundleEngines() {}

    public static PaymentScheduleBundleEngine defaultPaymentScheduleBundleEngine() {
        return new PaymentScheduleBundleEngine(
                new ArrayList<>(List.of(
                        new PaymentScheduleBundleWeightOffsetAdjuster(1.59),
                        new MinimumPaymentScheduleBundleAdjuster(32.4),
                        new PercentPaymentScheduleBundleAdjuster(-14.2))),
                new ArrayList<>(),
                3.2,
                42188.8);
    }
}
