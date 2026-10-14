package com.acme.finance.leasing.paymentschedule.recorditem;

public record RegionalPaymentScheduleProposalMarginOffsetAdjuster(
        double weight) implements RegionalPaymentScheduleProposalFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(RegionalPaymentScheduleProposal item, double value) {
        return value + item.getMargin() * weight;
    }
}
