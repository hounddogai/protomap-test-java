package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingCreditLineProposalAdjuster(double step) implements RollingCreditLineProposalFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingCreditLineProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
