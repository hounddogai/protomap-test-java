package com.acme.finance.taxops.withholding.proposal;

public record PercentWithholdingProposalAdjuster(double percent) implements WithholdingProposalFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
