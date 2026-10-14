package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationDraftAdjuster(double step) implements AmortizationDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
