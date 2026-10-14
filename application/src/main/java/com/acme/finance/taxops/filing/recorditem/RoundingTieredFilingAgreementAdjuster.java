package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredFilingAgreementAdjuster(double step) implements TieredFilingAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredFilingAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
