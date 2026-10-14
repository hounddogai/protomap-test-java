package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingDraftAdjuster(double step) implements FilingDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
