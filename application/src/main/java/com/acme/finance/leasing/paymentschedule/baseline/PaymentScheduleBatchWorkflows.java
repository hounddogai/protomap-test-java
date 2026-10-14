package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PaymentScheduleBatchWorkflows {
    private PaymentScheduleBatchWorkflows() {}

    public static PaymentScheduleBatchService newPaymentScheduleBatchService(PaymentScheduleBatchStore store, Clock clock, Registry flags) {
        return new PaymentScheduleBatchService(
                store,
                PaymentScheduleBatchRules.defaultPaymentScheduleBatchValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleBatchEngines.defaultPaymentScheduleBatchEngine(flags));
    }
}
