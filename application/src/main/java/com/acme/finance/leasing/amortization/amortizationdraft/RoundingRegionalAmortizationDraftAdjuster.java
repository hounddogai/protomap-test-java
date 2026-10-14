package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAmortizationDraftAdjuster(double step) implements RegionalAmortizationDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAmortizationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
