package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleScoreWorkflows {
    private PaymentScheduleScoreWorkflows() {}

    public static PaymentScheduleScoreManager newPaymentScheduleScoreManager(PaymentScheduleScoreStore store, Clock clock) {
        return new PaymentScheduleScoreManager(
                store,
                PaymentScheduleScoreRules.defaultPaymentScheduleScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
