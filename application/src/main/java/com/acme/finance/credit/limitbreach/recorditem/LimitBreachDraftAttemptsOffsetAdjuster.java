package com.acme.finance.credit.limitbreach.recorditem;

public record LimitBreachDraftAttemptsOffsetAdjuster(double weight) implements LimitBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(LimitBreachDraft item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
