package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalProposalAdjuster(double step) implements RenewalProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
