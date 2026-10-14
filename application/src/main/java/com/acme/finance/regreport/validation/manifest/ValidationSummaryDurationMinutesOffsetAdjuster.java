package com.acme.finance.regreport.validation.manifest;

public record ValidationSummaryDurationMinutesOffsetAdjuster(double weight) implements ValidationSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(ValidationSummary item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
