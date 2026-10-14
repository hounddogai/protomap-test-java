package com.acme.finance.credit.creditline.budget;

public record PrimaryCreditLineWindowExpiresAtOffsetAdjuster(double weight) implements PrimaryCreditLineWindowStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(PrimaryCreditLineWindow item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
