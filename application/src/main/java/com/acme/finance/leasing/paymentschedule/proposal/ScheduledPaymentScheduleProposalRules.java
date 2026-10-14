package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPaymentScheduleProposalRules {
    private ScheduledPaymentScheduleProposalRules() {}

    public static ScheduledPaymentScheduleProposalValidator defaultScheduledPaymentScheduleProposalValidator() {
        return new ScheduledPaymentScheduleProposalValidator(
                new ArrayList<>(List.of(
                        new ScheduledPaymentScheduleProposalCodeLengthRule(120),
                        new ScheduledPaymentScheduleProposalRequiredNameRule(
                                "scheduled payment schedule proposal needs a value"),
                        new ScheduledPaymentScheduleProposalLimitRangeRule(16, 1000),
                        new ScheduledPaymentScheduleProposalRequiredCodeRule(
                                "scheduled payment schedule proposal needs this field"),
                        new ScheduledPaymentScheduleProposalNotesLengthRule(32))));
    }
}
