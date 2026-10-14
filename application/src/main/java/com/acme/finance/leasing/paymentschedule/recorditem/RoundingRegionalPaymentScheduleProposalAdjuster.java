package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalPaymentScheduleProposalAdjuster(
        double step) implements RegionalPaymentScheduleProposalFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalPaymentScheduleProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
