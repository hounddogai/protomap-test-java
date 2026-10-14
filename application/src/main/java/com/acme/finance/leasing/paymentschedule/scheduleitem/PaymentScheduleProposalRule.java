package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.List;

/** A rule a payment schedule proposal must pass. Check returns its problems, or none. */
public interface PaymentScheduleProposalRule {
    List<String> check(PaymentScheduleProposal item);
}
