package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleLedgerEngines {
    private PaymentScheduleLedgerEngines() {}

    public static PaymentScheduleLedgerEngine defaultPaymentScheduleLedgerEngine() {
        return new PaymentScheduleLedgerEngine(
                new ArrayList<>(List.of(
                        new CapPaymentScheduleLedgerAdjuster(41777.0),
                        new TieredPaymentScheduleLedgerAdjuster(
                                new ArrayList<>(List.of(519.0, 7153.0, 7815.0)),
                                new ArrayList<>(List.of(1.08, 1.2, 0.93))),
                        new PaymentScheduleLedgerSequenceOffsetAdjuster(0.84),
                        new PercentPaymentScheduleLedgerAdjuster(9.5),
                        new RoundingPaymentScheduleLedgerAdjuster(0.5))),
                new ArrayList<>(),
                1.5,
                78775.2);
    }
}
