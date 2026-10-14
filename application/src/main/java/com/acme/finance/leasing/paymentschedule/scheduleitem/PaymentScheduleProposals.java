package com.acme.finance.leasing.paymentschedule.scheduleitem;

public final class PaymentScheduleProposals {
    private PaymentScheduleProposals() {}

    /** Starts a payment schedule proposal in status created. */
    public static PaymentScheduleProposal newPaymentScheduleProposal(String code, String label) {
        return new PaymentScheduleProposal(code, label, 0.0, 0.0, 0, 0.0, PaymentScheduleProposalStatus.CREATED);
    }
}
