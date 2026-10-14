package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleLedgerWorkflows {
    private PaymentScheduleLedgerWorkflows() {}

    public static PaymentScheduleLedgerCoordinator newPaymentScheduleLedgerCoordinator(PaymentScheduleLedgerStore store, Clock clock) {
        return new PaymentScheduleLedgerCoordinator(
                store,
                PaymentScheduleLedgerRules.defaultPaymentScheduleLedgerValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleLedgerEngines.defaultPaymentScheduleLedgerEngine());
    }
}
