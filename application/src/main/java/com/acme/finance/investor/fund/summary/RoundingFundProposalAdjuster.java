package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundProposalAdjuster(double step) implements FundProposalStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
