package com.acme.finance.credit.limitbreach.estimate;

public record DefaultLimitBreachQuotaDurationMinutesOffsetAdjuster(
        double weight) implements DefaultLimitBreachQuotaModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(DefaultLimitBreachQuota item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
