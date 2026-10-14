package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyNavProposalAdjuster(double step) implements LegacyNavProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyNavProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
