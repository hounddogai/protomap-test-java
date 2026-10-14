package com.acme.finance.leasing.paymentschedule.recorditem;

public final class RegionalPaymentScheduleProposals {
    private RegionalPaymentScheduleProposals() {}

    /** Starts a regional payment schedule proposal in status new. */
    public static RegionalPaymentScheduleProposal newRegionalPaymentScheduleProposal(String code, String name) {
        return new RegionalPaymentScheduleProposal(
                code,
                name,
                "",
                0.0,
                0.0,
                "",
                "",
                0.0,
                "",
                "",
                RegionalPaymentScheduleProposalStatus.NEW);
    }
}
