package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryConsolidationAgreementAdjuster(double step) implements PrimaryConsolidationAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryConsolidationAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
