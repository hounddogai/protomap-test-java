package com.acme.finance.investor.fund.summary;

public record PercentFundProposalAdjuster(double percent) implements FundProposalStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
