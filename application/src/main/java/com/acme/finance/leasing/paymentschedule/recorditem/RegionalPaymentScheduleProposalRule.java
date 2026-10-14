package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.List;

/** A rule a regional payment schedule proposal must pass. Check returns its problems, or none. */
public interface RegionalPaymentScheduleProposalRule {
    List<String> check(RegionalPaymentScheduleProposal item);
}
