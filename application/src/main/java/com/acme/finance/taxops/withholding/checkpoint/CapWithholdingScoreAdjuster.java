package com.acme.finance.taxops.withholding.checkpoint;

public record CapWithholdingScoreAdjuster(double cap) implements WithholdingScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingScore item, double value) {
        return Math.min(value, cap);
    }
}
