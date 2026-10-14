package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleAgreementEngines {
    private PaymentScheduleAgreementEngines() {}

    public static PaymentScheduleAgreementEngine defaultPaymentScheduleAgreementEngine() {
        return new PaymentScheduleAgreementEngine(
                new ArrayList<>(List.of(
                        new CapPaymentScheduleAgreementAdjuster(37653.0),
                        new PaymentScheduleAgreementWindowDaysOffsetAdjuster(1.31),
                        new MinimumPaymentScheduleAgreementAdjuster(38.6))),
                new ArrayList<>(),
                0.1,
                71893.3);
    }
}
