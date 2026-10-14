package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleEntryEngines {
    private PaymentScheduleEntryEngines() {}

    public static PaymentScheduleEntryEngine defaultPaymentScheduleEntryEngine() {
        return new PaymentScheduleEntryEngine(
                new ArrayList<>(List.of(
                        new CapPaymentScheduleEntryAdjuster(5039.0),
                        new PaymentScheduleEntryTaxRateOffsetAdjuster(1.61),
                        new MinimumPaymentScheduleEntryAdjuster(40.6),
                        new PercentPaymentScheduleEntryAdjuster(-23.1),
                        new TieredPaymentScheduleEntryAdjuster(
                                new ArrayList<>(List.of(6134.0, 7110.0, 8891.0, 9345.0)),
                                new ArrayList<>(List.of(1.17, 1.0, 1.15, 0.86))))),
                new ArrayList<>(),
                0.1,
                99402.5);
    }
}
