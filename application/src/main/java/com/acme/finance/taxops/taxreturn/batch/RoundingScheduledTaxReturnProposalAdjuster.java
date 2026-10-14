package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledTaxReturnProposalAdjuster(double step) implements ScheduledTaxReturnProposalFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledTaxReturnProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
