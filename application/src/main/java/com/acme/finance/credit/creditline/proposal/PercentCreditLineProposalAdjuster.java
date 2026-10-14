package com.acme.finance.credit.creditline.proposal;

public record PercentCreditLineProposalAdjuster(double percent) implements CreditLineProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
