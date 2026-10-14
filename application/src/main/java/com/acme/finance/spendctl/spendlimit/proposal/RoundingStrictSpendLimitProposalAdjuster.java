package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictSpendLimitProposalAdjuster(double step) implements StrictSpendLimitProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictSpendLimitProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
