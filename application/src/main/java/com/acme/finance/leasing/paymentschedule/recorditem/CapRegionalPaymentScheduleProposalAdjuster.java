package com.acme.finance.leasing.paymentschedule.recorditem;

public record CapRegionalPaymentScheduleProposalAdjuster(double cap) implements RegionalPaymentScheduleProposalFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalPaymentScheduleProposal item, double value) {
        return Math.min(value, cap);
    }
}
