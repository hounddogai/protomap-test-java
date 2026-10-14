package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingScoreAdjuster(double step) implements WithholdingScoreStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
