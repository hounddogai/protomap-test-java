package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleAgreementWorkflows {
    private PaymentScheduleAgreementWorkflows() {}

    public static PaymentScheduleAgreementCoordinator newPaymentScheduleAgreementCoordinator(PaymentScheduleAgreementStore store, Clock clock) {
        return new PaymentScheduleAgreementCoordinator(
                store,
                PaymentScheduleAgreementRules.defaultPaymentScheduleAgreementValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleAgreementEngines.defaultPaymentScheduleAgreementEngine());
    }
}
