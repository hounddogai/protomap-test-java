package com.acme.finance.taxops.withholding.checkpoint;

public record PercentWithholdingScoreAdjuster(double percent) implements WithholdingScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
