package com.acme.finance.taxops.filing.cycle;

public record FilingScoreAttemptsOffsetAdjuster(double weight) implements FilingScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(FilingScore item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
