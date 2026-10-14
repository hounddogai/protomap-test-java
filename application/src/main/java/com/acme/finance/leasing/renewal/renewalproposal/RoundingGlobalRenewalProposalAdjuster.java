package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalRenewalProposalAdjuster(double step) implements GlobalRenewalProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalRenewalProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
