package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachProposalAdjuster(double step) implements LimitBreachProposalFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
