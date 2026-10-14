package com.acme.finance.leasing.paymentschedule.recorditem;

public record PercentRegionalPaymentScheduleProposalAdjuster(
        double percent) implements RegionalPaymentScheduleProposalFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalPaymentScheduleProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
