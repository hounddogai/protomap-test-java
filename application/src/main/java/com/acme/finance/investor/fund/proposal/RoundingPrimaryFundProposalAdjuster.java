package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryFundProposalAdjuster(double step) implements PrimaryFundProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryFundProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
