package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleProposalWorkflows {
    private PaymentScheduleProposalWorkflows() {}

    public static PaymentScheduleProposalService newPaymentScheduleProposalService(PaymentScheduleProposalStore store, Clock clock) {
        return new PaymentScheduleProposalService(
                store,
                PaymentScheduleProposalRules.defaultPaymentScheduleProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
