package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineProposalAdjuster(double step) implements CreditLineProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
