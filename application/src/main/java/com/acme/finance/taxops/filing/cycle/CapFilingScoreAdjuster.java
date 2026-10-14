package com.acme.finance.taxops.filing.cycle;

public record CapFilingScoreAdjuster(double cap) implements FilingScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingScore item, double value) {
        return Math.min(value, cap);
    }
}
