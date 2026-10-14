package com.acme.finance.regreport.validation.target;

public record ValidationDraftBookingDateOffsetAdjuster(double weight) implements ValidationDraftStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ValidationDraft item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
