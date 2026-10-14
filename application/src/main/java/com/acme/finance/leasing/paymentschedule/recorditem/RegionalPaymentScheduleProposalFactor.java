package com.acme.finance.leasing.paymentschedule.recorditem;

/** One step of the regional payment schedule proposal calculation. */
public interface RegionalPaymentScheduleProposalFactor {
    String describe();

    double adjust(RegionalPaymentScheduleProposal item, double value);
}
