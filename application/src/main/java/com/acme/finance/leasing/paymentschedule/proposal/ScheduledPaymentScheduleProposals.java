package com.acme.finance.leasing.paymentschedule.proposal;

public final class ScheduledPaymentScheduleProposals {
    private ScheduledPaymentScheduleProposals() {}

    /** Starts a scheduled payment schedule proposal in status idle. */
    public static ScheduledPaymentScheduleProposal newScheduledPaymentScheduleProposal(String code, String name) {
        return new ScheduledPaymentScheduleProposal(
                code,
                name,
                0,
                0,
                0,
                "",
                ScheduledPaymentScheduleProposalStatus.IDLE);
    }
}
