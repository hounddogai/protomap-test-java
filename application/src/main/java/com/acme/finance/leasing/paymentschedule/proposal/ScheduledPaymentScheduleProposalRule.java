package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.List;

/** A rule a scheduled payment schedule proposal must pass. Check returns its problems, or none. */
public interface ScheduledPaymentScheduleProposalRule {
    List<String> check(ScheduledPaymentScheduleProposal item);
}
