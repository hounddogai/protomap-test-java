package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingDraftAdjuster(double step) implements WithholdingDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
