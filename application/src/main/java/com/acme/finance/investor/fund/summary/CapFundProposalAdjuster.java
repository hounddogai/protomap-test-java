package com.acme.finance.investor.fund.summary;

public record CapFundProposalAdjuster(double cap) implements FundProposalStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundProposal item, double value) {
        return Math.min(value, cap);
    }
}
