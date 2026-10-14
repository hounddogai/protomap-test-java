package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingDraftAdjuster(double step) implements FilingDraftAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
