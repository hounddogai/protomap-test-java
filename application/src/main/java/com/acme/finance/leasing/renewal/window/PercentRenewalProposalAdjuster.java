package com.acme.finance.leasing.renewal.window;

public record PercentRenewalProposalAdjuster(double percent) implements RenewalProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
