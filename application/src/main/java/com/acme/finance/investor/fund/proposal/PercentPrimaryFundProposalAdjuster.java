package com.acme.finance.investor.fund.proposal;

public record PercentPrimaryFundProposalAdjuster(double percent) implements PrimaryFundProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryFundProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
